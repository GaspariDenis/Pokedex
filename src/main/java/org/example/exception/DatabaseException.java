package org.example.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DatabaseException extends RuntimeException {
    public DatabaseException(String pack, String message) {
        Logger log = LoggerFactory.getLogger(pack);
        log.error(message);
        super(message);
    }
}
