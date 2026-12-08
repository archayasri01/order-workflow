
package com.orderworkflow.adapters.time;

import com.orderworkflow.domain.ports.TimeProvider;
import java.time.LocalDateTime;

public class SystemTimeAdapter implements TimeProvider {

    @Override
    public LocalDateTime now() {
        return LocalDateTime.now();
    }
}
