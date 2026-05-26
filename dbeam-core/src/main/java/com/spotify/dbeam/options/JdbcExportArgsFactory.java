/*-
 * -\-\-
 * DBeam Core
 * --
 * Copyright (C) 2016 - 2019 Spotify AB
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
package com.spotify.dbeam.options;

import static com.google.common.base.Preconditions.checkArgument;
import com.spotify.dbeam.args.JdbcAvroArgs;
import com.spotify.dbeam.args.JdbcConnectionArgs;
import com.spotify.dbeam.args.JdbcExportArgs;
import com.spotify.dbeam.args.QueryBuilderArgs;
import com.spotify.dbeam.avro.BeamJdbcAvroSchema;
import com.spotify.dbeam.beam.BeamHelper;
import java.io.IOException;
import java.time.Duration;
import java.time.Instant;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.time.temporal.TemporalAmount;
import java.util.Collections;
import java.util.Optional;
import org.apache.beam.sdk.options.PipelineOptions;

public class JdbcExportArgsFactory {

    private static DateTimeFormatter INSTANT_PARSER_WITH_ZONE = new DateTimeFormatterBuilder().parseCaseInsensitive().appendPattern("yyyy[-MM][-dd['T'HH[:mm[:ss]]]]").parseDefaulting(ChronoField.MONTH_OF_YEAR, 1).parseDefaulting(ChronoField.DAY_OF_MONTH, 1).parseDefaulting(ChronoField.HOUR_OF_DAY, 0).parseDefaulting(ChronoField.MINUTE_OF_HOUR, 0).parseDefaulting(ChronoField.SECOND_OF_MINUTE, 0).// optionally support offset id
    optionalStart().appendOffsetId().toFormatter().withZone(ZoneId.of("UTC"));

    public static JdbcExportArgs fromPipelineOptions(final PipelineOptions options) throws ClassNotFoundException, IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static QueryBuilderArgs createQueryArgs(final JdbcExportPipelineOptions options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Defaults to a Period of 1 days in case of empty. If partitionPeriod argument is a sub day unit
     * (e.g. hourly), then uses Duration (stored in seconds). Otherwise use Period.
     *
     * @param partitionPeriod partitionPeriod parameter to be parsed
     * @return A Period or Duration based on partitionPeriod
     */
    private static TemporalAmount partitionPeriodTemporalAmount(final String partitionPeriod) {
        if (partitionPeriod == null) {
            return Period.ofDays(1);
        } else if (partitionPeriod.contains("PT")) {
            return Duration.parse(partitionPeriod);
        } else {
            return Period.parse(partitionPeriod);
        }
    }

    private static QueryBuilderArgs createQueryBuilderArgs(final JdbcExportPipelineOptions options) throws IOException {
        checkArgument((options.getTable() != null) != (options.getSqlFile() != null), "Either --table or --sqlFile must be present");
        if (options.getSqlFile() != null) {
            return QueryBuilderArgs.createFromQuery(BeamHelper.readFromFile(options.getSqlFile()));
        } else {
            return QueryBuilderArgs.create(options.getTable());
        }
    }

    public static Instant parseInstant(String v) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Instant validatePartition(final Instant partitionDateTime, final Instant minPartitionDateTime) {
        checkArgument(partitionDateTime.isAfter(minPartitionDateTime), "Too old partition date %s. Use a partition date >= %s or use --skip-partition-check", partitionDateTime, minPartitionDateTime);
        return partitionDateTime;
    }
}
