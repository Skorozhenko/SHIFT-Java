package ru.shift.filefilter.statistics;

import ru.shift.filefilter.classification.ClassifiedLine;
import ru.shift.filefilter.classification.DataType;

public final class GeneralStatistics {

    private static final int AVG_SCALE = 10;

    private final StatisticsMode mode;
    private final IntegerStatistics integers = new IntegerStatistics();
    private final FloatStatistics floats = new FloatStatistics();
    private final StringStatistics strings = new StringStatistics();

    public GeneralStatistics(StatisticsMode mode) {
        this.mode = mode;
    }

    public void accept(ClassifiedLine cl) {
        if (cl == null) return;

        if (cl.type() == DataType.INTEGER) {
            integers.accept(cl.intValue());
        } else if (cl.type() == DataType.FLOAT) {
            floats.accept(cl.floatValue());
        } else {
            strings.accept(cl.originalLine());
        }
    }

    public StatisticsMode mode() {
        return mode;
    }

    public int avgScale() {
        return AVG_SCALE;
    }

    public IntegerStatistics integers() {
        return integers;
    }

    public FloatStatistics floats() {
        return floats;
    }

    public StringStatistics strings() {
        return strings;
    }
}