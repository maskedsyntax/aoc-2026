package aoc.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class Input {
    // private constructor means no other class can create an Input
    private Input() {
    }

    public static List<String> lines(int day) throws IOException {
        String fileName = String.format("day%02d.txt", day);
        Path path = Path.of("inputs", fileName);
        return Files.readAllLines(path);
    }

}
