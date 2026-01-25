package ru.shift.filefilter.io;

import ru.shift.filefilter.classification.DataType;

public class OutputFileNamer {

    private OutputFileNamer() {}

    public static String name(String outputFileNamePrefix, DataType dataType) {
        return switch (dataType) {
            case INTEGER -> outputFileNamePrefix + "Integer.txt";
            case FLOAT -> outputFileNamePrefix + "Float.txt";
            case STRING -> outputFileNamePrefix + "String.txt";
        };
    }
}
