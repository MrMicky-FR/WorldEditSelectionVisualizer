package fr.mrmicky.worldeditselectionvisualizer.selection;

import fr.mrmicky.worldeditselectionvisualizer.math.Vector3d;
import org.junit.jupiter.api.Test;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

public class PlayerSelectionTest {

    private final SelectionPoints points = new SelectionPoints(Collections.emptyList(), Collections.emptyList());

    @Test
    void testExpiration() throws InterruptedException {
        PlayerSelection expired = createSelection(1);
        PlayerSelection extended = createSelection(1);
        PlayerSelection delayRemoved = createSelection(1);

        extended.updateSelection(this.points, null, Vector3d.ZERO, 60);
        delayRemoved.updateSelection(this.points, null, Vector3d.ZERO, 0);

        assertSame(this.points, expired.clearIfExpired().getSelectionPoints());

        Thread.sleep(1100);

        assertNull(expired.clearIfExpired().getSelectionPoints());
        // The delay of a previous selection must not apply to the new one
        assertSame(this.points, extended.clearIfExpired().getSelectionPoints());
        // A delay of 0 disables the expiration
        assertSame(this.points, delayRemoved.clearIfExpired().getSelectionPoints());
    }

    private PlayerSelection createSelection(int expireSeconds) {
        PlayerSelection selection = new PlayerSelection(SelectionType.SELECTION);
        selection.updateSelection(this.points, null, Vector3d.ZERO, expireSeconds);
        return selection;
    }
}
