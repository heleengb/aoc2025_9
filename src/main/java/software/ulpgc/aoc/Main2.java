package software.ulpgc.aoc;

import software.ulpgc.aoc.controller.GeometryController;
import software.ulpgc.aoc.io.FileInputReader;
import software.ulpgc.aoc.view.ConsoleResultPrinter;

import java.nio.file.Path;

public class Main2 {
    private static final Path INPUT_PATH = Path.of("src", "main", "resources", "cuadrados.txt");

    public static void main(String[] args) {
        try {
            // IO
            var rawData = new FileInputReader(INPUT_PATH).readLines();

            // CONTROLLER
            long result = new GeometryController().calculateValidRectangleArea(rawData);

            // VIEW
            new ConsoleResultPrinter().show("Parte 2: Área Máxima Válida", result);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}