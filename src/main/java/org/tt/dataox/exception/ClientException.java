package org.tt.dataox.exception;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ClientException extends RuntimeException {

    public ClientException(String message) {
      super(message);
      log.error(message);
    }

  public ClientException(String message, Throwable cause) {
    super(message, cause);
  }
}
