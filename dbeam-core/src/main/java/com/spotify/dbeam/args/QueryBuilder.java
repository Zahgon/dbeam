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

import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Wrapper class for raw SQL query.
 */
class QueryBuilder implements Serializable {

    private static final long serialVersionUID = 35951701611L;

    private static final char SQL_STATEMENT_TERMINATOR = ';';

    private static final String DEFAULT_SELECT_CLAUSE = "SELECT *";

    private static final String DEFAULT_WHERE_CLAUSE = "WHERE 1=1";

    interface QueryBase {

        String getBaseSql();

        QueryBase withSelect(final String selectClause);
    }

    /**
     * Represents table-based query, which we have full control of.
     *
     * <p>Immutable entity.
     */
    private static class TableQueryBase implements QueryBase {

        private final String tableName;

        private final String selectClause;

        public TableQueryBase(final String tableName) {
            this(tableName, DEFAULT_SELECT_CLAUSE);
        }

        public TableQueryBase(final String tableName, final String selectClause) {
            this.tableName = tableName;
            this.selectClause = selectClause;
        }

        @Override
        public String getBaseSql() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public TableQueryBase withSelect(final String selectClause) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents user-provided raw query, which we have no control of.
     *
     * <p>Immutable entity.
     */
    private static class UserQueryBase implements QueryBase {

        private final String userSqlQuery;

        private final String selectClause;

        public UserQueryBase(final String userSqlQuery) {
            this(userSqlQuery, DEFAULT_SELECT_CLAUSE);
        }

        public UserQueryBase(final String userSqlQuery, final String selectClause) {
            this.userSqlQuery = removeTrailingSymbols(userSqlQuery);
            this.selectClause = selectClause;
        }

        @Override
        public String getBaseSql() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public UserQueryBase withSelect(String selectClause) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public int hashCode() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private final QueryBase base;

    private final List<String> whereConditions;

    private final Optional<String> limitStr;

    private QueryBuilder(final QueryBase base) {
        this.base = base;
        this.limitStr = Optional.empty();
        this.whereConditions = ImmutableList.of();
    }

    private QueryBuilder(final QueryBase base, final List<String> whereConditions, final Optional<String> limitStr) {
        this.base = base;
        this.whereConditions = whereConditions;
        this.limitStr = limitStr;
    }

    public static QueryBuilder fromTablename(final String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static QueryBuilder fromSqlQuery(final String sqlQuery) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public QueryBuilder withPartitionCondition(final String partitionColumn, final String startPointIncl, final String endPointExcl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String createSqlPartitionCondition(final String partitionColumn, final String startPointIncl, final String endPointExcl) {
        return String.format(" AND %s >= '%s' AND %s < '%s'", partitionColumn, startPointIncl, partitionColumn, endPointExcl);
    }

    public QueryBuilder withParallelizationCondition(final String partitionColumn, final long startPointIncl, final long endPoint, final boolean isEndPointExcl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String createSqlSplitCondition(final String partitionColumn, final long startPointIncl, final long endPoint, final boolean isEndPointExcl) {
        String upperBoundOperation = isEndPointExcl ? "<" : "<=";
        return String.format(" AND %s >= %s AND %s %s %s", partitionColumn, startPointIncl, partitionColumn, upperBoundOperation, endPoint);
    }

    /**
     * Returns generated SQL query string.
     *
     * @return generated SQL query string.
     */
    public String build() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static String removeTrailingSymbols(String sqlQuery) {
        // semicolon followed by any number of delimiters at the end of the string
        String regex = String.format("%c([\\s]*)$", SQL_STATEMENT_TERMINATOR);
        return sqlQuery.replaceAll(regex, "$1");
    }

    public QueryBuilder withLimit(long limit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Generates a new query to get MIN/MAX values for splitColumn.
     *
     * @param splitColumn column to use
     * @param minSplitColumnName MIN() column value alias
     * @param maxSplitColumnName MAX() column value alias
     * @return a new query builder
     */
    public QueryBuilder generateQueryToGetLimitsOfSplitColumn(String splitColumn, String minSplitColumnName, String maxSplitColumnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
