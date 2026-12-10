package com.coldchain.storage.platform.u202213185.eb7747u202213185.shared.infrastructure.persistence.jpa;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import java.util.Locale;

public class SnakeCasePluralNamingStrategy {
    private Identifier snake(Identifier id) {
        if (id == null) return null;
        String value = id.getText().replaceAll("([a-z0-9])([A-Z])", "$1_$2").replace('-', '_').toLowerCase(Locale.ROOT);
        return Identifier.toIdentifier(value, id.isQuoted());
    }
    public Identifier toPhysicalCatalogName(Identifier n, JdbcEnvironment e) { return snake(n); }
    public Identifier toPhysicalSchemaName(Identifier n, JdbcEnvironment e) { return snake(n); }
    public Identifier toPhysicalTableName(Identifier n, JdbcEnvironment e) {
        Identifier id = snake(n); if (id == null) return null;
        String value = id.getText(); if (!value.endsWith("s")) value += "s";
        return Identifier.toIdentifier(value, id.isQuoted());
    }
    public Identifier toPhysicalSequenceName(Identifier n, JdbcEnvironment e) { return snake(n); }
    public Identifier toPhysicalColumnName(Identifier n, JdbcEnvironment e) { return snake(n); }
}
