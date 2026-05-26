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

import com.google.api.client.util.Preconditions;
import com.spotify.dbeam.args.JdbcExportArgs;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Duration;
import java.time.Instant;
import java.time.Period;
import java.time.ZoneOffset;
import java.time.temporal.TemporalAmount;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PsqlReplicationCheck {

    private static final Logger LOGGER = LoggerFactory.getLogger(PsqlReplicationCheck.class);

    static final String REPLICATION_QUERY = "SELECT now() AS current_timestamp, " + "pg_last_xact_replay_timestamp() AS last_replication, " + "ROUND (( EXTRACT (EPOCH FROM now()) - " + "EXTRACT (EPOCH FROM pg_last_xact_replay_timestamp()) " + ") * 1000) AS replication_delay;";

    private final String replicationQuery;

    private final JdbcExportArgs jdbcExportArgs;

    public PsqlReplicationCheck(final JdbcExportArgs jdbcExportArgs, final String replicationQuery) {
        this.jdbcExportArgs = jdbcExportArgs;
        this.replicationQuery = replicationQuery;
    }

    public static PsqlReplicationCheck create(final JdbcExportArgs jdbcExportArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static void validateOptions(final JdbcExportArgs jdbcExportArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void checkReplication() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isReplicationDelayed() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    static boolean isReplicationDelayed(final Instant partition, final Instant lastReplication, final TemporalAmount partitionPeriod) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static Instant partitionPlusPeriod(final Instant partition, final TemporalAmount partitionPeriod) {
        if (partitionPeriod instanceof Period) {
            return partition.atOffset(ZoneOffset.UTC).plus(partitionPeriod).toInstant();
        } else {
            return partition.plus(partitionPeriod);
        }
    }

    static Instant queryReplication(final Connection connection, final String query) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Instant queryReplication() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
