package ru.shift.filefilter.io;

import ru.shift.filefilter.classification.DataType;
import ru.shift.filefilter.commandline.Config;

import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.Map;
import java.util.Set;

public final class WritersManager implements AutoCloseable {

    private final Config config;
    private final Map<DataType, BufferedWriter> writers = new EnumMap<>(DataType.class);

    private final Set<DataType> brokenTypes = EnumSet.noneOf(DataType.class);

    public WritersManager(Config config) {
        this.config = config;
    }

    public void write(DataType type, String line) {
        if (brokenTypes.contains(type)) {
            return;
        }

        try {
            BufferedWriter bw = writers.get(type);
            if (bw == null) {
                bw = openWriter(type);
                writers.put(type, bw);
            }

            bw.write(line);
            bw.newLine();
        } catch (Exception e) {
            brokenTypes.add(type);
            safeClose(type);

            System.err.println("Не удалось записать данные типа " + type + " в выходной файл.");
            System.err.println("Причина: " + e.getMessage());
            System.err.println("Дальнейшая запись для типа " + type + " будет пропущена.");
        }
    }

    private BufferedWriter openWriter(DataType type) throws Exception {
        String fileName = OutputFileNamer.name(config.outputFileNamePrefix(), type);
        Path outPath = config.outputDirectory().resolve(fileName);

        if (config.addToExistingFiles()) {
            return Files.newBufferedWriter(
                    outPath,
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.WRITE,
                    StandardOpenOption.APPEND
            );
        }

        return Files.newBufferedWriter(
                outPath,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.WRITE,
                StandardOpenOption.TRUNCATE_EXISTING
        );
    }

    private void safeClose(DataType type) {
        BufferedWriter bw = writers.remove(type);
        if (bw == null) return;

        try {
            bw.close();
        } catch (Exception ignored) {
        }
    }

    @Override
    public void close() {
        for (DataType type : writers.keySet().toArray(new DataType[0])) {
            safeClose(type);
        }
        writers.clear();
    }
}