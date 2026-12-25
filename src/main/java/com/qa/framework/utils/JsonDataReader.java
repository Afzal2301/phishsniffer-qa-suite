package com.qa.framework.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;

public final class JsonDataReader {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    private JsonDataReader() {
    }

    public static <T> List<T> readList(String fileName, Class<T> type) {
        try (InputStream in = JsonDataReader.class.getClassLoader().getResourceAsStream("testdata/" + fileName)) {
            if (in == null) {
                throw new IllegalArgumentException("Test data file not found: testdata/" + fileName);
            }
            return MAPPER.readValue(in, MAPPER.getTypeFactory().constructCollectionType(List.class, type));
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + fileName, e);
        }
    }
}
