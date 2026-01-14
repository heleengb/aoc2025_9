package software.ulpgc.aoc.controller;

import software.ulpgc.aoc.command.BoundingBoxAreaCommand;
import software.ulpgc.aoc.command.ValidRectangleAreaCommand;
import software.ulpgc.aoc.model.Point;
import software.ulpgc.aoc.model.PointSpace;

import java.util.List;
import java.util.stream.Collectors;

public class GeometryController {

    // parsear puntos
    private PointSpace buildSpace(List<String> rawData) {
        List<Point> points = rawData.stream()
                .map(line -> {
                    String[] parts = line.split(",");
                    return new Point(
                            Integer.parseInt(parts[0].trim()),
                            Integer.parseInt(parts[1].trim())
                    );
                })
                .collect(Collectors.toList());
        return new PointSpace(points);
    }

    public long calculateSimpleMaxArea(List<String> data) {
        PointSpace space = buildSpace(data);
        return new BoundingBoxAreaCommand().execute(space);
    }

    public long calculateValidRectangleArea(List<String> data) {
        PointSpace space = buildSpace(data);
        return new ValidRectangleAreaCommand().execute(space);
    }
}