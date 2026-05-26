/*-
 * -\-\-
 * DBeam Core
 * --
 * Copyright (C) 2016 - 2018 Spotify AB
 * --
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 * -/-/-
 */
package com.spotify.dbeam.avro;

import static com.google.common.base.Preconditions.checkArgument;
import com.google.common.collect.ImmutableMap;
import com.google.common.io.CountingOutputStream;
import com.spotify.dbeam.args.JdbcAvroArgs;
import com.spotify.dbeam.args.JdbcExportArgs;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import org.apache.avro.Schema;
import org.apache.avro.file.CodecFactory;
import org.apache.avro.file.DataFileConstants;
import org.apache.avro.file.DataFileWriter;
import org.apache.avro.generic.GenericDatumWriter;
import org.apache.avro.generic.GenericRecord;
import org.apache.beam.sdk.extensions.avro.io.AvroIO;
import org.apache.beam.sdk.extensions.avro.io.DynamicAvroDestinations;
import org.apache.beam.sdk.io.Compression;
import org.apache.beam.sdk.io.DefaultFilenamePolicy;
import org.apache.beam.sdk.io.FileBasedSink;
import org.apache.beam.sdk.io.ShardNameTemplate;
import org.apache.beam.sdk.io.WriteFiles;
import org.apache.beam.sdk.io.WriteFilesResult;
import org.apache.beam.sdk.io.fs.ResourceId;
import org.apache.beam.sdk.options.ValueProvider;
import org.apache.beam.sdk.options.ValueProvider.StaticValueProvider;
import org.apache.beam.sdk.transforms.PTransform;
import org.apache.beam.sdk.transforms.SerializableFunctions;
import org.apache.beam.sdk.util.MimeTypes;
import org.apache.beam.sdk.values.PCollection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SuppressWarnings("checkstyle:AbbreviationAsWordInName")
public class JdbcAvroIO {

    private static final String DEFAULT_SHARD_TEMPLATE = ShardNameTemplate.INDEX_OF_MAX;

    public static PTransform<PCollection<String>, WriteFilesResult<Void>> createWrite(final String filenamePrefix, final String filenameSuffix, final Schema schema, final JdbcAvroArgs jdbcAvroArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static class JdbcAvroSink<UserT> extends FileBasedSink<UserT, Void, String> {

        private static final long serialVersionUID = 937707428038L;

        private final DynamicAvroDestinations<?, Void, String> dynamicDestinations;

        private final JdbcAvroArgs jdbcAvroArgs;

        JdbcAvroSink(final ValueProvider<ResourceId> filenamePrefix, final DynamicAvroDestinations<UserT, Void, String> dynamicDestinations, final JdbcAvroArgs jdbcAvroArgs) {
            super(filenamePrefix, dynamicDestinations, Compression.UNCOMPRESSED);
            this.dynamicDestinations = dynamicDestinations;
            this.jdbcAvroArgs = jdbcAvroArgs;
        }

        @Override
        public WriteOperation<Void, String> createWriteOperation() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class JdbcAvroWriteOperation extends FileBasedSink.WriteOperation<Void, String> {

        private static final long serialVersionUID = 305340251350L;

        private final DynamicAvroDestinations<?, Void, String> dynamicDestinations;

        private final JdbcAvroArgs jdbcAvroArgs;

        private JdbcAvroWriteOperation(final FileBasedSink<?, Void, String> sink, final DynamicAvroDestinations<?, Void, String> dynamicDestinations, final JdbcAvroArgs jdbcAvroArgs) {
            super(sink);
            this.dynamicDestinations = dynamicDestinations;
            this.jdbcAvroArgs = jdbcAvroArgs;
        }

        @Override
        public FileBasedSink.Writer<Void, String> createWriter() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private static class JdbcAvroWriter extends FileBasedSink.Writer<Void, String> {

        private static final Logger LOGGER = LoggerFactory.getLogger(JdbcAvroWriter.class);

        // 1 MB
        private static final int SYNC_INTERVAL = DataFileConstants.DEFAULT_SYNC_INTERVAL * 16;

        private final DynamicAvroDestinations<?, Void, String> dynamicDestinations;

        private final JdbcAvroArgs jdbcAvroArgs;

        private DataFileWriter<GenericRecord> dataFileWriter;

        private Connection connection;

        private JdbcAvroMetering metering;

        private CountingOutputStream countingOutputStream;

        JdbcAvroWriter(FileBasedSink.WriteOperation<Void, String> writeOperation, DynamicAvroDestinations<?, Void, String> dynamicDestinations, JdbcAvroArgs jdbcAvroArgs) {
            super(writeOperation, MimeTypes.BINARY);
            this.dynamicDestinations = dynamicDestinations;
            this.jdbcAvroArgs = jdbcAvroArgs;
            this.metering = JdbcAvroMetering.create();
        }

        public Void getDestination() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        // uses internal test functionality.
        @SuppressWarnings("deprecation")
        @Override
        protected void prepareWrite(final WritableByteChannel channel) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        private ResultSet executeQuery(final String query) throws Exception {
            checkArgument(connection != null, "JDBC connection was not properly created");
            final PreparedStatement statement = connection.prepareStatement(query, ResultSet.TYPE_FORWARD_ONLY, ResultSet.CONCUR_READ_ONLY);
            statement.setFetchSize(jdbcAvroArgs.fetchSize());
            if (jdbcAvroArgs.statementPreparator() != null) {
                jdbcAvroArgs.statementPreparator().setParameters(statement);
            }
            if (jdbcAvroArgs.preCommand() != null && !jdbcAvroArgs.preCommand().isEmpty()) {
                final Statement stmt = connection.createStatement();
                for (String command : jdbcAvroArgs.preCommand()) {
                    stmt.execute(command);
                }
            }
            final long startTime = System.nanoTime();
            LOGGER.info("jdbcavroio : Executing query with fetchSize={} (this might take a few minutes) ...", statement.getFetchSize());
            final ResultSet resultSet = statement.executeQuery();
            this.metering.exposeExecuteQueryMs((System.nanoTime() - startTime) / 1000000L);
            checkArgument(resultSet != null, "JDBC resultSet was not properly created");
            return resultSet;
        }

        @Override
        public void write(final String query) throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected void finishWrite() throws Exception {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
