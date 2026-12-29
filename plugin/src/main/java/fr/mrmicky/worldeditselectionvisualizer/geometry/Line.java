package fr.mrmicky.worldeditselectionvisualizer.geometry;

import fr.mrmicky.worldeditselectionvisualizer.math.Vector3d;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class Line implements Shape {

    private final Vector3d start;
    private final Vector3d direction;
    private final Vector3d gap;
    private final int segments;
    private final int points;

    public Line(Vector3d start, Vector3d end, double pointsDistance) {
        this.start = start;
        this.direction = end.subtract(start);
        double length = this.direction.length();
        int fullSegments = (int) (length / pointsDistance);
        this.segments = Math.max(1, fullSegments);
        this.points = (length % pointsDistance == 0) ? fullSegments : fullSegments + 1;
        this.gap = this.direction.divide(this.segments);
    }

    @Override
    public void render(Vector3d viewerOrigin, VectorRenderer renderer) {
        // Find the closest particle to the viewerOrigin, t is the position on the line from 0 (start) to 1 (end)
        double t = viewerOrigin.subtract(this.start).dot(this.direction) / this.direction.lengthSquared();
        int closestIndex = (int) Math.round(Math.min(Math.max(t, 0), 1) * this.segments);

        // Render toward the end, until a particle is too far
        for (int i = closestIndex; i < this.points; i++) {
            if (!renderPoint(i, renderer)) {
                break;
            }
        }

        // Render toward the start, until a particle is too far
        for (int i = closestIndex - 1; i >= 0; i--) {
            if (!renderPoint(i, renderer)) {
                break;
            }
        }
    }

    private boolean renderPoint(int index, VectorRenderer renderer) {
        double x = this.start.getX() + this.gap.getX() * index;
        double y = this.start.getY() + this.gap.getY() * index;
        double z = this.start.getZ() + this.gap.getZ() * index;

        return renderer.render(x, y, z);
    }
}
