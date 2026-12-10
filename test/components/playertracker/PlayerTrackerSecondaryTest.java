package components.playertracker;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

/**
 * JUnit 4 tests for secondary and {@code Object} methods in
 * {@code PlayerTrackerSecondary}.
 */
public class PlayerTrackerSecondaryTest {

    /** Floating-point comparison tolerance. */
    private static final double EPSILON = 1e-9;

    /** First player points for average test. */
    private static final int AVG_POINTS_A = 10;

    /** Second player points for average test. */
    private static final int AVG_POINTS_B = 20;

    /** Expected average points. */
    private static final double EXPECTED_AVG = 15.0;

    /** First player points for highest-player test. */
    private static final int HIGH_POINTS_A = 12;

    /** Second player points for highest-player test. */
    private static final int HIGH_POINTS_B = 28;

    /** Third player points for highest-player test. */
    private static final int HIGH_POINTS_C = 19;

    /** Points for equal tracker instances. */
    private static final int EQUAL_POINTS = 20;

    /** Points for unequal tracker instance. */
    private static final int DIFFERENT_POINTS = 5;

    /** Points for {@code toString} test. */
    private static final int TO_STRING_POINTS = 14;

   /**
 * Creates a new empty tracker instance.
 *
 * @return a new empty {@code PlayerTracker1L} instance
 */
private PlayerTracker createNewEmpty() {
    return new PlayerTracker1L();
}

    /** Tests average stat on an empty tracker. */
    @Test
    public void testAvgStatEmpty() {
        PlayerTracker tracker = this.createNewEmpty();
        assertEquals(0.0, tracker.avgStat("points"), EPSILON);
    }

    /** Tests average stat across multiple players. */
    @Test
    public void testAvgStatMultiplePlayers() {
        PlayerTracker tracker = this.createNewEmpty();
        tracker.addPlayer("Alice");
        tracker.addPlayer("Bob");
        tracker.updateStat("Alice", "points", AVG_POINTS_A);
        tracker.updateStat("Bob", "points", AVG_POINTS_B);
        assertEquals(EXPECTED_AVG, tracker.avgStat("points"), EPSILON);
    }

    /** Tests highest player on an empty tracker. */
    @Test
    public void testHighestPlayerEmpty() {
        PlayerTracker tracker = this.createNewEmpty();
        assertEquals("", tracker.highestPlayer("points"));
    }

    /** Tests highest player returns player with maximum stat. */
    @Test
    public void testHighestPlayerMultiplePlayers() {
        PlayerTracker tracker = this.createNewEmpty();
        tracker.addPlayer("Alice");
        tracker.addPlayer("Bob");
        tracker.addPlayer("Cara");
        tracker.updateStat("Alice", "points", HIGH_POINTS_A);
        tracker.updateStat("Bob", "points", HIGH_POINTS_B);
        tracker.updateStat("Cara", "points", HIGH_POINTS_C);
        assertEquals("Bob", tracker.highestPlayer("points"));
    }

    /** Tests {@code equals} and {@code hashCode} on equal instances. */
    @Test
    public void testEqualsAndHashCodeEqualInstances() {
        PlayerTracker first = this.createNewEmpty();
        first.addPlayer("Alice");
        first.updateStat("Alice", "points", EQUAL_POINTS);

        PlayerTracker second = this.createNewEmpty();
        second.addPlayer("Alice");
        second.updateStat("Alice", "points", EQUAL_POINTS);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    /** Tests {@code equals} returns false when stats differ. */
    @Test
    public void testEqualsDifferentStats() {
        PlayerTracker first = this.createNewEmpty();
        first.addPlayer("Alice");
        first.updateStat("Alice", "points", EQUAL_POINTS);

        PlayerTracker second = this.createNewEmpty();
        second.addPlayer("Alice");
        second.updateStat("Alice", "points", DIFFERENT_POINTS);

        assertNotEquals(first, second);
    }

    /** Tests {@code toString} contains player name and stat. */
    @Test
    public void testToStringContainsPlayerAndStat() {
        PlayerTracker tracker = this.createNewEmpty();
        tracker.addPlayer("Alice");
        tracker.updateStat("Alice", "points", TO_STRING_POINTS);
        String rendered = tracker.toString();
        assertTrue(rendered.contains("Alice"));
        assertTrue(rendered.contains(Integer.toString(TO_STRING_POINTS)));
    }

}
