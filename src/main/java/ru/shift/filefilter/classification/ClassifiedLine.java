package ru.shift.filefilter.classification;

import java.math.BigDecimal;
import java.math.BigInteger;

public record ClassifiedLine(
        DataType type,
        String originalLine,
        BigInteger intValue,
        BigDecimal floatValue
) {
    public static ClassifiedLine integer(String originalLine, BigInteger v) {
        return new ClassifiedLine(DataType.INTEGER, originalLine, v, null);
    }

    public static ClassifiedLine floating(String originalLine, BigDecimal v) {
        return new ClassifiedLine(DataType.FLOAT, originalLine, null, v);
    }

    public static ClassifiedLine string(String originalLine) {
        return new ClassifiedLine(DataType.STRING, originalLine, null, null);
    }
}
