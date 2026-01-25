package ru.shift.filefilter.app;

import ru.shift.filefilter.classification.ClassifiedLine;
import ru.shift.filefilter.classification.LineClassifier;
import ru.shift.filefilter.commandline.Config;
import ru.shift.filefilter.io.WritersManager;
import ru.shift.filefilter.statistics.GeneralStatistics;
import ru.shift.filefilter.util.ConsolePrinter;

import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.Path;

public final class FilterApplication {

    public void run(Config config) {
        prepareOutputDirectory(config.outputDirectory());

        LineClassifier classifier = new LineClassifier();
        GeneralStatistics statistics = new GeneralStatistics(config.statisticsMode());

        try (WritersManager writers = new WritersManager(config)) {
            for (Path inputFile : config.inputFiles()) {
                processFile(inputFile, config, classifier, writers, statistics);
            }
        } catch (Exception e) {
            throw new RuntimeException("Ошибка при записи результатов: " + e.getMessage(), e);
        }

        ConsolePrinter.print(statistics);
    }

    private void prepareOutputDirectory(Path outputDir) {
        try {
            if (Files.exists(outputDir) && !Files.isDirectory(outputDir)) {
                throw new IllegalArgumentException("Путь -o не является директорией: " + outputDir);
            }
            Files.createDirectories(outputDir);
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            throw new RuntimeException("Не удалось подготовить директорию вывода: " + outputDir);
        }
    }

    private void processFile(
            Path inputFile,
            Config config,
            LineClassifier classifier,
            WritersManager writers,
            GeneralStatistics statistics
    ) {
        if (!Files.exists(inputFile)) {
            System.err.println("Входной файл не найден: " + inputFile);
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(inputFile, config.inputCharset())) {
            String line;
            while ((line = reader.readLine()) != null) {
                ClassifiedLine classified = classifier.classify(line);
                statistics.accept(classified);
                writers.write(classified.type(), classified.originalLine());
            }
        } catch (Exception e) {
            System.err.println("Не удалось обработать файл: " + inputFile);
        }
    }
}