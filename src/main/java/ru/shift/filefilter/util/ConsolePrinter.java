package ru.shift.filefilter.util;

import ru.shift.filefilter.statistics.StatisticsMode;
import ru.shift.filefilter.statistics.GeneralStatistics;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class ConsolePrinter {

    private ConsolePrinter() {}

    public static void print(GeneralStatistics stats) {
        printIntegers(stats);
        printFloats(stats);
        printStrings(stats);
    }

    private static void printIntegers(GeneralStatistics stats) {
        System.out.println("INTEGERS");
        long count = stats.integers().count();
        System.out.println("count: " + count);

        if (stats.mode() == StatisticsMode.FULL) {
            if (count == 0) {
                System.out.println("no data");
            } else {
                System.out.println("min: " + stats.integers().min());
                System.out.println("max: " + stats.integers().max());
                System.out.println("sum: " + stats.integers().sum());
                BigDecimal avg = stats.integers().avg(stats.avgScale());
                System.out.println("avg: " + formatIntegerAverage(avg));
            }
        }
        System.out.println();
    }

    private static void printFloats(GeneralStatistics stats) {
        System.out.println("FLOATS");
        long count = stats.floats().count();
        System.out.println("count: " + count);

        if (stats.mode() == StatisticsMode.FULL) {
            if (count == 0) {
                System.out.println("no data");
            } else {
                System.out.println("min: " + formatDecimal(stats.floats().min()));
                System.out.println("max: " + formatDecimal(stats.floats().max()));
                System.out.println("sum: " + formatDecimal(stats.floats().sum()));
                BigDecimal avg = stats.floats().avg(stats.avgScale());
                System.out.println("avg: " + formatDecimal(avg));
            }
        }
        System.out.println();
    }

    private static void printStrings(GeneralStatistics stats) {
        System.out.println("STRINGS");
        long count = stats.strings().count();
        System.out.println("count: " + count);

        if (stats.mode() == StatisticsMode.FULL) {
            if (count == 0) {
                System.out.println("no data");
            } else {
                System.out.println("minLen: " + stats.strings().minLen());
                System.out.println("maxLen: " + stats.strings().maxLen());
            }
        }
        System.out.println();
    }

    private static String formatDecimal(BigDecimal value) {
        if (value == null) return "not data";
        return value.setScale(4, RoundingMode.HALF_UP).toPlainString();
    }

    private static String formatIntegerAverage(BigDecimal avg) {
        if (avg == null) return "not data";
        return avg.toBigInteger().toString();
    }
}