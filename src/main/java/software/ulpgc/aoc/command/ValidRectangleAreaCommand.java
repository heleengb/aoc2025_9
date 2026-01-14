package software.ulpgc.aoc.command;

import software.ulpgc.aoc.model.Point;
import software.ulpgc.aoc.model.PointSpace;
import java.util.stream.IntStream;

// Parte 2: Área de rectángulos válidos (sin intersecciones y dentro del polígono)
public class ValidRectangleAreaCommand implements AreaCommand {

    // Record interno para transportar datos del candidato
    private record Candidate(int minX, int maxX, int minY, int maxY, double cx, double cy, long area) {}

    @Override
    public long execute(PointSpace space) {
        int n = space.size();

        return IntStream.range(0, n).parallel()
                .boxed()
                .flatMap(i -> IntStream.range(i + 1, n)
                        .mapToObj(j -> createCandidate(space.get(i), space.get(j))))
                .filter(c -> isValid(c, space))
                .mapToLong(Candidate::area)
                .max()
                .orElse(0L);
    }

    private Candidate createCandidate(Point p1, Point p2) {
        int minX = Math.min(p1.x(), p2.x());
        int maxX = Math.max(p1.x(), p2.x());
        int minY = Math.min(p1.y(), p2.y());
        int maxY = Math.max(p1.y(), p2.y());

        // Área inclusiva (+1)
        long area = (long) (maxX - minX + 1) * (maxY - minY + 1);

        return new Candidate(minX, maxX, minY, maxY, (minX + maxX) / 2.0, (minY + maxY) / 2.0, area);
    }

    private boolean isValid(Candidate rect, PointSpace space) {
        // Verificar centro
        if (!space.containsCenter(rect.cx, rect.cy)) return false;

        // Verificar paredes
        return !space.intersectsWalls(rect.minX, rect.maxX, rect.minY, rect.maxY);
    }
}