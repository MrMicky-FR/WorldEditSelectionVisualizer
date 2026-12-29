package fr.mrmicky.worldeditselectionvisualizer.geometry;

import fr.mrmicky.worldeditselectionvisualizer.math.Vector3d;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class EllipseTest {

    @ParameterizedTest
    @CsvSource({
            "20, 3, 0",
            "0, 3, -20", // the sign only changes the direction, not the size
            "15, 3, -15", // the horizontal radius is the length of (x, z)
            "2, 20, 2",
    })
    void testVerticalPointsDistance(double radiusX, double radiusY, double radiusZ) {
        double distance = 0.5;
        Vector3d radius = new Vector3d(radiusX, radiusY, radiusZ);
        List<Vector3d> points = new ArrayList<>();

        new Ellipse.Vertical(new Vector3d(5, 60, -5), radius, distance)
                .render(Vector3d.ZERO, (x, y, z) -> points.add(new Vector3d(x, y, z)));

        double maxGap = 0;

        for (int i = 0; i < points.size(); i++) {
            maxGap = Math.max(maxGap, points.get(i).distance(points.get((i + 1) % points.size())));
        }

        // The number of points is rounded, so the distance is not exact
        assertTrue(maxGap > distance * 0.95 && maxGap < distance * 1.05, "Largest gap: " + maxGap);
    }
}
