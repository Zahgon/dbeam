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
package com.spotify.dbeam.jobs;

import com.google.common.base.Preconditions;
import com.spotify.dbeam.args.JdbcExportArgs;
import com.spotify.dbeam.avro.BeamJdbcAvroSchema;
import com.spotify.dbeam.avro.JdbcAvroIO;
import com.spotify.dbeam.avro.JdbcAvroMetering;
import com.spotify.dbeam.beam.BeamHelper;
import com.spotify.dbeam.beam.MetricsHelper;
import com.spotify.dbeam.options.DBeamPipelineOptions;
import com.spotify.dbeam.options.JdbcExportArgsFactory;
import com.spotify.dbeam.options.JdbcExportPipelineOptions;
import com.spotify.dbeam.options.JobNameConfiguration;
import com.spotify.dbeam.options.OutputOptions;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;
import java.util.Map;
import org.apache.avro.Schema;
import org.apache.beam.runners.direct.DirectOptions;
import org.apache.beam.sdk.Pipeline;
import org.apache.beam.sdk.PipelineResult;
import org.apache.beam.sdk.options.PipelineOptions;
import org.apache.beam.sdk.options.PipelineOptionsFactory;
import org.apache.beam.sdk.transforms.Create;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JdbcAvroJob {

    private static Logger LOGGER = LoggerFactory.getLogger(JdbcAvroJob.class);

    private final PipelineOptions pipelineOptions;

    private final Pipeline pipeline;

    private final JdbcExportArgs jdbcExportArgs;

    private final String output;

    private final boolean dataOnly;

    private final long minRows;

    public JdbcAvroJob(final PipelineOptions pipelineOptions, final Pipeline pipeline, final JdbcExportArgs jdbcExportArgs, final String output, final boolean dataOnly, final long minRows) {
        this.pipelineOptions = pipelineOptions;
        this.pipeline = pipeline;
        this.jdbcExportArgs = jdbcExportArgs;
        this.output = output;
        this.dataOnly = dataOnly;
        this.minRows = minRows;
        Preconditions.checkArgument(this.output != null && this.output.length() > 0, "'output' must be defined");
    }

    public static JdbcAvroJob create(final PipelineOptions pipelineOptions, final String output) throws IOException, ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JdbcAvroJob create(final PipelineOptions pipelineOptions) throws IOException, ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JdbcAvroJob create(final String[] cmdLineArgs) throws IOException, ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PipelineOptions buildPipelineOptions(final String[] cmdLineArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void configureVersion() {
        final String dbeamVersion = this.getClass().getPackage().getImplementationVersion();
        LOGGER.info("{} {} version {}", this.getClass().getPackage().getImplementationTitle(), this.getClass().getSimpleName(), dbeamVersion);
        pipelineOptions.as(DBeamPipelineOptions.class).setDBeamVersion(dbeamVersion);
    }

    public void prepareExport() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Schema createSchema(final Connection connection) throws Exception {
        if (this.jdbcExportArgs.inputAvroSchema().isPresent()) {
            return this.jdbcExportArgs.inputAvroSchema().get();
        } else {
            return BeamJdbcAvroSchema.createSchema(this.pipeline, jdbcExportArgs, connection);
        }
    }

    public Pipeline getPipeline() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JdbcExportArgs getJdbcExportArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getOutput() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PipelineOptions getPipelineOptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void checkMetrics(PipelineResult pipelineResult) throws FailedValidationException {
        final Map<String, Long> metrics = MetricsHelper.getMetrics(pipelineResult);
        if (!this.dataOnly) {
            BeamHelper.saveMetrics(metrics, output);
        }
        final Long recordCount = metrics.getOrDefault(JdbcAvroMetering.RECORD_COUNT_METRIC_NAME, 0L);
        if (recordCount < this.minRows) {
            throw new FailedValidationException(String.format("Unexpected number of rows in the output: got %d, expecting at least %d", recordCount, this.minRows));
        }
    }

    public PipelineResult runAndWait() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PipelineResult runExport() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void main(String[] cmdLineArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
