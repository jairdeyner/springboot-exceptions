package com.jair.exceptions.springboot_exceptions.models;

import java.time.Instant;

public record Error(
        String message,
        String error,
        int status,
        Instant timestamp) {

}
