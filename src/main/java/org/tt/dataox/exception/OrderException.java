package org.tt.dataox.exception;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class OrderException extends RuntimeException {

    public OrderException(String message) {
        super(message);
        log.error(message);
    }

    public OrderException(String message, Throwable cause) {
    super(message, cause);
  }
}
