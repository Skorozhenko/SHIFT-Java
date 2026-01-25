package ru.shift.filefilter.statistics;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

public final class IntegerStatistics {

    private long count = 0;
    private BigInteger min = null;
    private BigInteger max = null;
    private BigInteger sum = BigInteger.ZERO;

    public void accept(BigInteger value) {
        if (value == null) return;

        count++;
        sum = sum.add(value);

        if (min == null || value.compareTo(min) < 0) min = value;
        if (max == null || value.compareTo(max) > 0) max = value;
    }

    public long count() {
        return count;
    }

    public BigInteger min() {
        return min;
    }

    public BigInteger max() {
        return max;
    }

    public BigInteger sum() {
        return sum;
    }

    public BigDecimal avg(int scale) {
        if (count == 0) return null;
        return new BigDecimal(sum).divide(BigDecimal.valueOf(count), scale, RoundingMode.HALF_UP);
    }
}