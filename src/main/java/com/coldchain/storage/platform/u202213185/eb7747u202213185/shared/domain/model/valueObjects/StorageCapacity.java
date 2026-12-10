package com.coldchain.storage.platform.u202213185.eb7747u202213185.shared.domain.model.valueObjects;

import java.math.BigDecimal;
import java.util.Objects;

public record StorageCapacity(BigDecimal amount,
                              CapacityUnit unit) {
    private static final BigDecimal ZERO = BigDecimal.ZERO;
    private static final BigDecimal MAX_AMOUNT =
            new BigDecimal("9999999999999.99");

    public StorageCapacity {
        Objects.requireNonNull(amount, "Amount cannot be null");
        Objects.requireNonNull(unit, "Unit cannot be null");

        if (amount.compareTo(ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Storage capacity cannot be negative");
        }

        if (amount.compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException(
                    "Storage capacity exceeds DECIMAL(15,2)");
        }

        if (amount.scale() > 2) {
            BigDecimal normalized = amount.stripTrailingZeros();

            if (normalized.scale() > 2) {
                throw new IllegalArgumentException(
                        "Storage capacity supports up to two decimal places");
            }
        }
    }

    public StorageCapacity subtract(StorageCapacity other) {

        Objects.requireNonNull(other, "Other capacity cannot be null");

        if (this.unit != other.unit) {
            throw new IllegalArgumentException(
                    "Storage capacity units must match");
        }

        BigDecimal result = this.amount.subtract(other.amount);

        if (result.compareTo(ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Insufficient storage capacity");
        }

        return new StorageCapacity(result, this.unit);
    }

    @Override
    public boolean equals(Object object) {

        if (this == object) return true;

        if (!(object instanceof StorageCapacity other)) {
            return false;
        }

        return this.amount.compareTo(other.amount) == 0
                && this.unit == other.unit;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }

}
