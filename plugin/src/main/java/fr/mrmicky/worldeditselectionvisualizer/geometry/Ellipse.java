package fr.mrmicky.worldeditselectionvisualizer.geometry;

import fr.mrmicky.worldeditselectionvisualizer.math.Vector3d;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class Ellipse implements Shape {

    private static final double TWO_PI = 2 * Math.PI;

    private final Vector3d[] points;

    // The two axes must be perpendicular
    private Ellipse(Vector3d center, Vector3d axisA, Vector3d axisB, double pointsDistance) {
        double maxRadius = Math.max(axisA.length(), axisB.length());

        this.points = new Vector3d[(int) Math.round((maxRadius * TWO_PI) / pointsDistance)];

        for (int i = 0; i < this.points.length; i++) {
            double angle = i * TWO_PI / this.points.length;

            this.points[i] = center
                    .add(axisA.multiply(Math.cos(angle)))
                    .add(axisB.multiply(Math.sin(angle)));
        }
    }

    @Override
    public void render(Vector3d viewerOrigin, VectorRenderer renderer) {
        for (Vector3d point : this.points) {
            renderer.render(point.getX(), point.getY(), point.getZ());
        }
    }

    /**
     * An ellipse on the X and Z axes, the Y radius is ignored.
     */
    public static class Horizontal extends Ellipse {

        public Horizontal(Vector3d center, Vector3d radius, double pointsDistance) {
            super(center, new Vector3d(radius.getX(), 0, 0), new Vector3d(0, 0, radius.getZ()), pointsDistance);
        }
    }

    /**
     * An ellipse on the Y axis and the horizontal direction given by the X and Z radius.
     */
    public static class Vertical extends Ellipse {

        public Vertical(Vector3d center, Vector3d radius, double pointsDistance) {
            super(center, radius.withY(0), new Vector3d(0, radius.getY(), 0), pointsDistance);
        }
    }
}
