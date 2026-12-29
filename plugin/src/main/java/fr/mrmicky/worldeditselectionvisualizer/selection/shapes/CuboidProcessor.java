package fr.mrmicky.worldeditselectionvisualizer.selection.shapes;

import com.sk89q.worldedit.regions.CuboidRegion;
import fr.mrmicky.worldeditselectionvisualizer.compat.RegionAdapter;
import fr.mrmicky.worldeditselectionvisualizer.config.VisualizationConfig;
import fr.mrmicky.worldeditselectionvisualizer.geometry.Line;
import fr.mrmicky.worldeditselectionvisualizer.geometry.Point;
import fr.mrmicky.worldeditselectionvisualizer.geometry.Shape;
import fr.mrmicky.worldeditselectionvisualizer.math.Vector3d;
import fr.mrmicky.worldeditselectionvisualizer.selection.SelectionPoints;
import org.jspecify.annotations.NullMarked;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@NullMarked
public class CuboidProcessor extends ShapeProcessor<CuboidRegion> {

    public CuboidProcessor() {
        super(CuboidRegion.class);
    }

    @Override
    protected SelectionPoints processSelection(CuboidRegion region,
                                               RegionAdapter adapter,
                                               VisualizationConfig config) {
        List<Shape> primary = new ArrayList<>(12);
        List<Shape> secondary = new ArrayList<>();
        Vector3d min = adapter.getMinimumPoint();
        Vector3d max = adapter.getMaximumPoint().add(1, 1, 1);
        Vector3d origin = adapter.getCuboidPos1().add(0.5, 0.5, 0.5);
        int height = region.getHeight();
        double secondaryDistance = config.secondary().getPointsDistance();
        double lineGap = config.secondary().getLinesGap();

        List<Vector3d> bottomCorners = Arrays.asList(
                min,
                min.withX(max.getX()),
                max.withY(min.getY()),
                min.withZ(max.getZ())
        );

        createLinesFromBottom(primary, secondary, bottomCorners, height, config);

        if (lineGap > 0 && config.hasCuboidTopBottom()) {
            int width = region.getWidth();
            for (double offset = lineGap; offset < width; offset += lineGap) {
                Vector3d start = min.add(offset, 0, 0);
                Vector3d startTop = start.add(0, height, 0);
                Vector3d end = min.add(offset, 0, region.getLength());
                Vector3d endTop = end.add(0, height, 0);

                secondary.add(new Line(start, end, secondaryDistance));
                secondary.add(new Line(startTop, endTop, secondaryDistance));
            }
        }

        return new SelectionPoints(primary, secondary, new Point(origin));
    }
}
