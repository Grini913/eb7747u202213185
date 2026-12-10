package com.coldchain.storage.platform.u202213185.eb7747u202213185.storage.domain.model.valueObjects;

import java.util.regex.Pattern;

public record ColdRoomCode(String value) {
    private static final Pattern PATTERN =
            Pattern.compile("^CC-\\d{6}$");

    public ColdRoomCode {
        if (value == null) {
            throw new IllegalArgumentException(
                    "Incident code cannot be null."
            );
        }

        value = value.trim();

        if (!PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException(
                    "Invalid incident code format."
            );
        }
    }
}
