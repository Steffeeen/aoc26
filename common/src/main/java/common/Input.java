package common;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Locale;

public final class Input {
    private Input() {}

    public static String loadInput(int day) throws IOException {
        return readFile(Path.of("inputs", dayName(day) + ".txt"));
    }

    public static String loadTestInput(int day) throws IOException {
        return readFile(Path.of("examples", dayName(day) + ".txt"));
    }

    public static String loadTestInput(int day, String extra) throws IOException {
        if (!extra.matches("[A-Za-z0-9_-]+")) {
            throw new IllegalArgumentException("Example name must use letters, digits, underscores or hyphens.");
        }
        return readFile(Path.of("examples", dayName(day) + "_" + extra + ".txt"));
    }

    private static String dayName(int day) {
        return String.format(Locale.ROOT, "day%02d", day);
    }

    private static String readFile(Path path) throws IOException {
        try {
            return Files.readString(path);
        } catch (NoSuchFileException e) {
            throw new IOException("Add your puzzle input or example to " + path.toAbsolutePath(), e);
        }
    }
}
