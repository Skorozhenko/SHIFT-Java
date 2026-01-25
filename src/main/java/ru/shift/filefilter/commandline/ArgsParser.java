package ru.shift.filefilter.commandline;

import ru.shift.filefilter.statistics.StatisticsMode;

import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class ArgsParser {
    private ArgsParser() {};

    public static Config parse(String[] args) {
        Path outputDirectory = Path.of(".");
        String outputFileNamePrefix = "";
        boolean addToExistingFiles = false;
        boolean shortStatisticsRequest = false;
        boolean fullStatisticsRequest = false;
        List<Path> inputFiles = new ArrayList<>();

        for (int i = 0; i < args.length; i++) {
            String arg = args[i];

            switch (arg) {
                case "-o" -> {
                    if (i + 1 >= args.length) {
                        throw new IllegalArgumentException("Опция -o требует значение (директория).");
                    }
                    if (args[i + 1].startsWith("-")) {
                        throw new IllegalArgumentException(
                                "Опция -o требует значение (директория), а не другую опцию: "
                                + args[i + 1]
                        );
                    }
                    outputDirectory = Path.of(args[++i]);
                }
                case "-p" -> {
                    if (i + 1 >= args.length) {
                        throw new IllegalArgumentException("Опция -p требует значение (префикс).");
                    }
                    if (args[i + 1].startsWith("-")) {
                        throw new IllegalArgumentException(
                                "Опция -p требует значение (префикс), а не другую опцию: "
                                + args[i + 1]
                        );
                    }
                    outputFileNamePrefix = args[++i];
                }
                case "-a" -> addToExistingFiles = true;
                case "-s" -> shortStatisticsRequest = true;
                case "-f" -> fullStatisticsRequest = true;
                default -> {
                    if (arg.startsWith("-")) {
                        throw new IllegalArgumentException("Неизвестная опция: " + arg);
                    }
                    inputFiles.add(Path.of(arg));
                }
            }
        }

        if (inputFiles.isEmpty()) {
            throw new IllegalArgumentException("""
                    Не указаны входные файлы.
                    Пример:
                      java -jar target\\SHIFT-Java-1.0-SNAPSHOT.jar -f -p sample- in1.txt in2.txt
                    """.trim());
        }

        if (shortStatisticsRequest && fullStatisticsRequest) {
            throw new IllegalArgumentException("Опции -s и -f взаимоисключающие.");
        }

        StatisticsMode statisticsMode = fullStatisticsRequest
                ? StatisticsMode.FULL
                : StatisticsMode.SHORT;

        return new Config(
                outputDirectory,
                outputFileNamePrefix,
                addToExistingFiles,
                statisticsMode,
                StandardCharsets.UTF_8,
                inputFiles
        );
    }
}
