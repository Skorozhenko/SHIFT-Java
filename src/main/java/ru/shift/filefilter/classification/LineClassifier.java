package ru.shift.filefilter.classification;

import java.math.BigDecimal;
import java.math.BigInteger;

public final class LineClassifier {

    public ClassifiedLine classify(String line) {
        String trimmed = line.trim();

        if (trimmed.isEmpty()) {
            return ClassifiedLine.string(line);
        }

        try {
            BigInteger integerValue = new BigInteger(trimmed);
            return ClassifiedLine.integer(line, integerValue);
        } catch (NumberFormatException ignored) {
            // не целое
        }

        try {
            BigDecimal floatValue = new BigDecimal(trimmed);
            return ClassifiedLine.floating(line, floatValue);
        } catch (NumberFormatException ignored) {
            // не число
        }

        return ClassifiedLine.string(line);
    }
}
