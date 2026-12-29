package fr.mrmicky.worldeditselectionvisualizer.selection.shapes;

import com.sk89q.worldedit.regions.CylinderRegion;
import fr.mrmicky.worldeditselectionvisualizer.compat.RegionAdapter;
import fr.mrmicky.worldeditselectionvisualizer.config.VisualizationConfig;
import fr.mrmicky.worldeditselectionvisualizer.geometry.Ellipse;
import fr.mrmicky.worldeditselectionvisualizer.geometry.Line;
import fr.mrmicky.worldeditselectionvisualizer.geometry.Point;
import fr.mrmicky.worldeditselectionvisualizer.geometry.Shape;
import fr.mrmicky.worldeditselectionvisualizer.math.Vector3d;
import fr.mrmicky.worldeditselectionvisualizer.selection.SelectionPoints;
import org.jspecify.annotations.NullMarked;

import java.util.ArrayList;
import java.util.List;

@NullMarked
public class CylinderProcessor extends ShapeProcessor<CylinderRegion> {

    private static final double INCREMENT = Math.PI / 4;

    public CylinderProcessor() {
        super(CylinderRegion.class);
    }

    @Override
    protected SelectionPoints processSelection(CylinderRegion region,
                                               RegionAdapter adapter,
                                               VisualizationConfig config) {
        Vector3d min = adapter.getMinimumPoint();
        Vector3d max = adapter.getMaximumPoint().add(1, 1, 1);
        Vector3d radius = new Vector3d(region.getWidth() / 2.0, 0, region.getLength() / 2.0);
        Vector3d bottomCenter = adapter.getCenter().withY(min.getY()).add(0.5, 0.0, 0.5);
        Vector3d topCenter = bottomCenter.withY(max.getY());
        Vector3d middleCenter = bottomCenter.add(0, region.getHeight() / 2.0, 0);
        double primaryDistance = config.primary().getPointsDistance();
        double secondaryDistance = config.secondary().getPointsDistance();
        List<Shape> primary = new ArrayList<>(14); // 2 + 3 * 4
        List<Shape> secondary = new ArrayList<>(12); // 3 * 4

        primary.add(new Ellipse.Horizontal(bottomCenter, radius, primaryDistance));
        primary.add(new Ellipse.Horizontal(topCenter, radius, primaryDistance));

        for (int i = 0; i < 8; i++) {
            double x = radius.getX() * Math.cos(i * INCREMENT);
            double z = radius.getZ() * Math.sin(i * INCREMENT);

            Vector3d bottom = bottomCenter.add(x, 0, z);
            Vector3d top = bottom.withY(topCenter.getY());

            List<Shape> lines = (i % 2 == 0) ? primary : secondary;
            double pointsDistance = (i % 2 == 0) ? primaryDistance : secondaryDistance;

            lines.add(new Line(bottom, top, pointsDistance));
            lines.add(new Line(bottom, bottomCenter, pointsDistance));
            lines.add(new Line(top, topCenter, pointsDistance));
        }

        return new SelectionPoints(primary, secondary, new Point(middleCenter));
    }
}
