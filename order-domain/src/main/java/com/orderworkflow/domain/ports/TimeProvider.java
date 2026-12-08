
package com.orderworkflow.domain.ports;

import java.time.LocalDateTime;

public interface TimeProvider {

    LocalDateTime now();
}
