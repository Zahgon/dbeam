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
package com.spotify.dbeam.beam;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.Charsets;
import com.google.common.io.CharStreams;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.time.Duration;
import java.util.Map;
import javax.annotation.Nullable;
import org.apache.beam.sdk.Pipeline;
import org.apache.beam.sdk.PipelineResult;
import org.apache.beam.sdk.io.FileSystems;
import org.apache.beam.sdk.io.fs.MatchResult;
import org.apache.beam.sdk.io.fs.ResourceId;
import org.apache.beam.sdk.util.MimeTypes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BeamHelper {

    private static Logger LOGGER = LoggerFactory.getLogger(BeamHelper.class);

    public static PipelineResult waitUntilDone(final PipelineResult result, final Duration exportTimeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void writeToFile(final String filename, final ByteBuffer contents) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void saveStringOnSubPath(final String path, final String subPath, final String contents) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static ObjectMapper MAPPER = new ObjectMapper();

    public static void saveMetrics(final Map<String, Long> metrics, final String output) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String readFromFile(final String fileSpec) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
