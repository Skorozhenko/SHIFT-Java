package ru.shift.filefilter.statistics;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class FloatStatistics {
    private long count = 0;
    private BigDecimal min = null;
    private BigDecimal max = null;
    private BigDecimal sum = BigDecimal.ZERO;

    public void accept(BigDecimal value) {
        if (value == null) return;

        count++;
        sum = sum.add(value);

        if (min == null || value.compareTo(min) < 0) min = value;
        if (max == null || value.compareTo(max) > 0) max = value;
    }

    public long count() {
        return count;
    }

    public BigDecimal min() {
        return min;
    }

    public BigDecimal max() {
        return max;
    }

    public BigDecimal sum() {
        return sum;
    }

    public BigDecimal avg(int scale) {
        if (count == 0) return null;
        return sum.divide(BigDecimal.valueOf(count), scale, RoundingMode.HALF_UP);
    }
}
