package com.coldchain.storage.platform.u202213185.eb7747u202213185.storage.domain.model.aggregates;

import java.util.regex.Pattern;

public record ColdRoom(String value) {
    private static final Pattern PATTERN =
            Pattern.compile("^CC-\\d{4}-\\d{4}$");

    public ColdRoom {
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
