package fr.mrmicky.worldeditselectionvisualizer.compat;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.math.Vector2;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.sk89q.worldedit.regions.CylinderRegion;
import com.sk89q.worldedit.regions.EllipsoidRegion;
import com.sk89q.worldedit.regions.Region;
import fr.mrmicky.worldeditselectionvisualizer.compat.v7.utils.RegionTransforms7;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RegionTransformsTest {

    @Test
    void testRotateEllipsoid() {
        Region region = new EllipsoidRegion(BlockVector3.at(1, 10, 4), Vector3.at(2, 3, 5));
        Region rotated = RegionTransforms7.originTransform(region, new AffineTransform().rotateY(-90), Vector3.ZERO);

        assertEquals(Vector3.at(-4, 10, 1), rotated.getCenter());
        assertEquals(region.getLength(), rotated.getWidth());
        assertEquals(region.getWidth(), rotated.getLength());
        assertEquals(region.getVolume(), rotated.getVolume());
    }

    @Test
    void testFlipCylinder() {
        Region region = new CylinderRegion(BlockVector3.at(4, 0, 6), Vector2.at(3, 5), 10, 14);
        Region flipped = RegionTransforms7.originTransform(region, new AffineTransform().scale(-1, 1, 1), Vector3.ZERO);

        assertEquals(Vector3.at(-4, 12, 6), flipped.getCenter());
        assertEquals(region.getWidth(), flipped.getWidth());
        assertEquals(region.getLength(), flipped.getLength());
        assertEquals(region.getVolume(), flipped.getVolume());
    }
}
