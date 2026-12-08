package com.orderworkflow.adapters.time;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class SystemTimeAdapterTest {

    @Test
    void shouldReturnCurrentTime() {
        SystemTimeAdapter adapter = new SystemTimeAdapter();

        LocalDateTime result = adapter.now();

        assertNotNull(result);
    }
}