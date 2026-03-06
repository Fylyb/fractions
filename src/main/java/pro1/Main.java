package pro1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        String userDir = System.getProperty("user.dir");
        Path inputDir = Paths.get(userDir, "input");
        Path outputDir = Paths.get(userDir, "output");

        try {
            if (!Files.exists(outputDir)) {
                Files.createDirectories(outputDir);
            }

            try (Stream<Path> paths = Files.list(inputDir)) {
                paths.filter(Files::isRegularFile)
                        .filter(p -> p.toString().endsWith(".csv"))
                        .forEach(file -> processFile(file, outputDir));
            }
        }
        catch (IOException e) {
            System.err.println(e);
        }
    }

    private static void processFile(Path inputFile, Path outputDir) {
        Path outputFile = outputDir.resolve(inputFile.getFileName());

        try (BufferedReader reader = Files.newBufferedReader(inputFile);
             BufferedWriter writer = Files.newBufferedWriter(outputFile)) {

            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(";");
                if (parts.length == 2) {
                    String name = parts[0].trim();
                    String scoreString = parts[1].trim();

                    Fraction score = Fraction.parse(scoreString);
                    ExamRecord record = new ExamRecord(name, score);

                    String formattedScore = record.getScore().toString().replace(" ", "");
                    writer.write(record.getPersonId() + "," + formattedScore);
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println(e);
        }
    }
}
