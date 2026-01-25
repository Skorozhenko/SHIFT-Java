package ru.shift.filefilter.commandline;

import ru.shift.filefilter.statistics.StatisticsMode;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;

public record Config(
        Path outputDirectory,
        String outputFileNamePrefix,
        boolean addToExistingFiles,
        StatisticsMode statisticsMode,
        Charset inputCharset,
        List<Path> inputFiles
) {
    public Config {
        if (outputDirectory == null) outputDirectory = Path.of(".");
        if (outputFileNamePrefix == null) outputFileNamePrefix = "";
        if (statisticsMode == null) statisticsMode = StatisticsMode.SHORT;
        if (inputCharset == null) inputCharset = StandardCharsets.UTF_8;

        if (inputFiles == null) {
            inputFiles = List.of();
        } else {
            inputFiles = List.copyOf(inputFiles);
        }
    }

    public static Config defaultConfig(List<Path> inputFiles) {
        return new Config(
                Path.of("."),
                "",
                false,
                StatisticsMode.SHORT,
                StandardCharsets.UTF_8,
                inputFiles
        );
    }
}
