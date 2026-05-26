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

import org.apache.beam.sdk.metrics.Counter;
import org.apache.beam.sdk.metrics.Gauge;
import org.apache.beam.sdk.metrics.Metrics;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class JdbcAvroMetering {

    public static final String RECORD_COUNT_METRIC_NAME = "recordCount";

    private final int countReportEvery;

    private final int logEvery;

    private final Logger logger = LoggerFactory.getLogger(JdbcAvroMetering.class);

    private Counter recordCount = Metrics.counter(this.getClass().getCanonicalName(), RECORD_COUNT_METRIC_NAME);

    private Counter executeQueryElapsedMs = Metrics.counter(this.getClass().getCanonicalName(), "executeQueryElapsedMs");

    private Counter writeElapsedMs = Metrics.counter(this.getClass().getCanonicalName(), "writeElapsedMs");

    private Gauge msPerMillionRows = Metrics.gauge(this.getClass().getCanonicalName(), "msPerMillionRows");

    private Gauge rowsPerMinute = Metrics.gauge(this.getClass().getCanonicalName(), "rowsPerMinute");

    private Counter bytesWritten = Metrics.counter(this.getClass().getCanonicalName(), "bytesWritten");

    private long rowCount = 0;

    private long writeIterateStartTime;

    public JdbcAvroMetering(int countReportEvery, int logEvery) {
        this.countReportEvery = countReportEvery;
        this.logEvery = logEvery;
    }

    public static JdbcAvroMetering create() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Increment and report counters to Beam SDK and logs. To avoid slowing down the writes, counts
     * are reported every x 1000s of rows. This exposes the job progress.
     */
    public void incrementRecordCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void exposeWriteElapsed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public long startWriteMeter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void exposeExecuteQueryMs(final long elapsedMs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void exposeWrittenBytes(final long count) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
