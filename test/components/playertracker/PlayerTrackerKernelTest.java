package components.playertracker;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Set;

import org.junit.Test;

/**
 * JUnit 4 tests for {@code PlayerTrackerKernel} and {@code Standard} methods
 * in {@code PlayerTracker1L}.
 */
public class PlayerTrackerKernelTest {

    /** Initial points value. */
    private static final int INITIAL_POINTS = 24;

    /** Updated points value. */
    private static final int UPDATED_POINTS = 30;

    /** Points value for clear test. */
    private static final int CLEAR_POINTS = 15;

    /** Points value for transferFrom test. */
    private static final int TRANSFER_POINTS = 18;

    /** Expected count after adding one player. */
    private static final int ONE_PLAYER = 1;

    /** Expected count after adding two players. */
    private static final int TWO_PLAYERS = 2;
/**
 * Creates a new empty tracker instance.
 *
 * @return a new empty {@code PlayerTracker1L} instance
 */
private PlayerTracker createNewEmpty() {
    return new PlayerTracker1L();
}


    /** Tests empty constructor state. */
    @Test
    public void testConstructorEmpty() {
        PlayerTracker tracker = this.createNewEmpty();
        assertTrue(tracker.allPlayers().isEmpty());
    }

    /** Tests adding a single player initializes stat to zero. */
    @Test
    public void testAddPlayerSingle() {
        PlayerTracker tracker = this.createNewEmpty();
        tracker.addPlayer("Alice");
        Set<String> players = tracker.allPlayers();
        assertEquals(ONE_PLAYER, players.size());
        assertTrue(players.contains("Alice"));
        assertEquals(0, tracker.getStat("Alice", "points"));
    }

    /** Tests adding multiple players. */
    @Test
    public void testAddPlayerMultiple() {
        PlayerTracker tracker = this.createNewEmpty();
        tracker.addPlayer("Alice");
        tracker.addPlayer("Bob");
        Set<String> players = tracker.allPlayers();
        assertEquals(TWO_PLAYERS, players.size());
        assertTrue(players.contains("Alice"));
        assertTrue(players.contains("Bob"));
    }

    /** Tests updating and reading back stat values. */
    @Test
    public void testUpdateAndGetStat() {
        PlayerTracker tracker = this.createNewEmpty();
        tracker.addPlayer("Alice");
        tracker.updateStat("Alice", "points", INITIAL_POINTS);
        assertEquals(INITIAL_POINTS, tracker.getStat("Alice", "points"));
        tracker.updateStat("Alice", "points", UPDATED_POINTS);
        assertEquals(UPDATED_POINTS, tracker.getStat("Alice", "points"));
    }

    /** Tests zero stat values and unrecorded stats. */
    @Test
    public void testGetStatZeroBoundary() {
        PlayerTracker tracker = this.createNewEmpty();
        tracker.addPlayer("Alice");
        tracker.updateStat("Alice", "assists", 0);
        assertEquals(0, tracker.getStat("Alice", "assists"));
        assertEquals(0, tracker.getStat("Alice", "unrecorded"));
    }

    /** Tests clearing all entries. */
    @Test
    public void testClear() {
        PlayerTracker tracker = this.createNewEmpty();
        tracker.addPlayer("Alice");
        tracker.updateStat("Alice", "points", CLEAR_POINTS);
        tracker.clear();
        assertTrue(tracker.allPlayers().isEmpty());
    }

    /** Tests creating a new empty instance. */
    @Test
    public void testNewInstance() {
        PlayerTracker tracker = this.createNewEmpty();
        tracker.addPlayer("Alice");
        PlayerTracker fresh = tracker.newInstance();
        assertTrue(fresh.allPlayers().isEmpty());
        assertFalse(tracker.allPlayers().isEmpty());
    }

    /** Tests transferring state and resetting source. */
    @Test
    public void testTransferFrom() {
        PlayerTracker source = this.createNewEmpty();
        source.addPlayer("Alice");
        source.updateStat("Alice", "points", TRANSFER_POINTS);

        PlayerTracker dest = this.createNewEmpty();
        dest.addPlayer("Bob");
        dest.transferFrom(source);

        assertTrue(source.allPlayers().isEmpty());
        assertEquals(ONE_PLAYER, dest.allPlayers().size());
        assertTrue(dest.allPlayers().contains("Alice"));
        assertEquals(TRANSFER_POINTS, dest.getStat("Alice", "points"));
    }

}
