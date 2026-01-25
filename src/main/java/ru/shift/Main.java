package ru.shift;

import ru.shift.filefilter.app.FilterApplication;
import ru.shift.filefilter.commandline.ArgsParser;
import ru.shift.filefilter.commandline.Config;

public final class Main {

    public static void main(String[] args) {
        try {
            Config config = ArgsParser.parse(args);
            new FilterApplication().run(config);
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка аргументов: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Неожиданная ошибка: " + e.getMessage());
        }
    }
}