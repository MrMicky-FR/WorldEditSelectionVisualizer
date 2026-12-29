package fr.mrmicky.worldeditselectionvisualizer.geometry;

import fr.mrmicky.worldeditselectionvisualizer.math.Vector3d;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LineTest {

    private static final Vector3d START = new Vector3d(-10, 5, 3);
    private static final Vector3d END = new Vector3d(10, 15, 23);

    // The line has a length of 30, with 6 particles separated by 6 blocks
    private static final double POINTS_DISTANCE = 5.5;
    private static final List<Vector3d> POINTS = Arrays.asList(
            START,
            new Vector3d(-6, 7, 7),
            new Vector3d(-2, 9, 11),
            new Vector3d(2, 11, 15),
            new Vector3d(6, 13, 19),
            END
    );

    /**
     * Rendering starts near the viewer and stops at the first particle out of range in
     * each direction: this must not skip or duplicate any of the visible particles.
     */
    @ParameterizedTest
    @CsvSource({
            "0, 10, 13, 1 2 3 4", // on the line
            "8, 10, 5, 2 3", // next to the line
            "-10, 5, 3, 0 1 2", // at the start
            "-6, 7, 7, 0 1 2 3", // near the start
            "10, 15, 23, 3 4 5", // at the end
            "-16, 2, -3, 0", // before the start
            "16, 18, 29, 5", // after the end
            "0, 100, 13, ''", // too far
    })
    void testRenderVisiblePoints(double x, double y, double z, String visiblePoints) {
        Vector3d viewer = new Vector3d(x, y, z);
        List<Vector3d> rendered = new ArrayList<>();

        new Line(START, END, POINTS_DISTANCE).render(viewer, (px, py, pz) -> {
            Vector3d point = new Vector3d(px, py, pz);

            if (viewer.distance(point) > 13) {
                return false;
            }

            rendered.add(point.round()); // ignore floating-point errors
            return true;
        });

        List<Vector3d> expected = Arrays.stream(visiblePoints.split(" "))
                .filter(index -> !index.isEmpty())
                .map(index -> POINTS.get(Integer.parseInt(index)))
                .collect(Collectors.toList());
        rendered.sort(Comparator.comparingDouble(Vector3d::getX));

        assertEquals(expected, rendered);
    }
}
