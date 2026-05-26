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
package com.spotify.dbeam.args;

import static com.google.common.base.Preconditions.checkState;
import java.io.Serializable;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ParallelQueryBuilder implements Serializable {

    private static final long serialVersionUID = 90553911340L;

    /**
     * Helper function which finds the min and max limits for the given split column with the
     * partition conditions.
     *
     * @return A long array of two elements, with [0] being min and [1] being max.
     * @throws SQLException when there is an exception retrieving the max and min fails.
     */
    static long[] findInputBounds(final Connection connection, final QueryBuilder queryBuilder, final String splitColumn) throws SQLException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class QueryRange {

        // always inclusive
        private final long startPointIncl;

        // inclusivity controlled by isEndPointExcl
        private final long endPoint;

        private final boolean isEndPointExcl;

        public QueryRange(long startPointIncl, long endPoint, boolean isEndPointExcl) {
            this.startPointIncl = startPointIncl;
            this.endPoint = endPoint;
            this.isEndPointExcl = isEndPointExcl;
        }

        public long getStartPointIncl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public long getEndPoint() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public boolean isEndPointExcl() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Given a min, max and expected queryParallelism, generate all required queries that should be
     * executed.
     *
     * @param min minimum value to filter splitColumn
     * @param max maximium value to filter splitColumn
     * @param parallelism max number of queries to generate
     * @param splitColumn the column that will be use to split and parallelize queries
     * @param queryBuilder template query builder
     * @return a list of SQL queries
     */
    protected static List<String> queriesForBounds(final long min, final long max, final int parallelism, final String splitColumn, final QueryBuilder queryBuilder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given a min, max and expected queryParallelism, generate all required queries that should be
     * executed.
     *
     * @param min minimum value to filter splitColumn
     * @param max maximium value to filter splitColumn
     * @param parallelism max number of queries to generate
     * @return A list query ranges
     */
    protected static List<QueryRange> generateRanges(final long min, final long max, final int parallelism) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
