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
package com.spotify.dbeam.args;

import com.google.auto.value.AutoValue;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.sql.PreparedStatement;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import org.apache.avro.file.CodecFactory;

@AutoValue
public abstract class JdbcAvroArgs implements Serializable {

    private static final long serialVersionUID = 774966612L;

    public abstract JdbcConnectionArgs jdbcConnectionConfiguration();

    @Nullable
    public abstract StatementPreparator statementPreparator();

    public abstract int fetchSize();

    public abstract String avroCodec();

    public abstract List<String> preCommand();

    public abstract String arrayMode();

    public abstract Boolean nullableArrayItems();

    abstract Builder builder();

    public CodecFactory getCodecFactory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @AutoValue.Builder
    abstract static class Builder {

        abstract Builder setJdbcConnectionConfiguration(JdbcConnectionArgs jdbcConnectionArgs);

        abstract Builder setStatementPreparator(StatementPreparator statementPreparator);

        abstract Builder setFetchSize(int fetchSize);

        abstract Builder setAvroCodec(String avroCodec);

        abstract Builder setPreCommand(List<String> preCommand);

        abstract Builder setArrayMode(String arrayMode);

        abstract Builder setNullableArrayItems(Boolean nullableArrayItems);

        abstract JdbcAvroArgs build();
    }

    public static JdbcAvroArgs create(final JdbcConnectionArgs jdbcConnectionArgs, final int fetchSize, final String avroCodec, final List<String> preCommand, final String arrayMode, final Boolean nullableArrayItems) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JdbcAvroArgs create(final JdbcConnectionArgs jdbcConnectionArgs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public interface StatementPreparator extends Serializable {

        void setParameters(PreparedStatement preparedStatement) throws Exception;
    }
}
