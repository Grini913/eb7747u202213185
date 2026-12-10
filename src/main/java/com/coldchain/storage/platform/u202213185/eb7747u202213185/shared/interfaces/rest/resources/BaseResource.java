package com.coldchain.storage.platform.u202213185.eb7747u202213185.shared.interfaces.rest.resources;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

public abstract class BaseResource {
    protected <T> ResponseEntity<T> created(Object id, T body) {
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();
        return ResponseEntity.created(location).body(body);
    }

    /** 200 OK. */
    protected <T> ResponseEntity<T> ok(T body) {
        return ResponseEntity.ok(body);
    }

    /** 204 No Content. */
    protected ResponseEntity<Void> noContent() {
        return ResponseEntity.noContent().build();
    }

    /** 404 Not Found sin cuerpo. */
    protected <T> ResponseEntity<T> notFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
