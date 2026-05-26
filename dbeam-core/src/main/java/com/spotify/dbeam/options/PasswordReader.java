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
package com.spotify.dbeam.options;

import com.spotify.dbeam.beam.BeamHelper;
import java.io.IOException;
import java.util.Optional;
import org.apache.beam.sdk.io.FileSystems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class PasswordReader {

    private static final Logger LOGGER = LoggerFactory.getLogger(PasswordReader.class);

    private final KmsDecrypter kmsDecrypter;

    PasswordReader(KmsDecrypter kmsDecrypter) {
        this.kmsDecrypter = kmsDecrypter;
    }

    static final PasswordReader INSTANCE = new PasswordReader(KmsDecrypter.decrypter().build());

    Optional<String> readPassword(final DBeamPipelineOptions options) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
