package components.playertracker;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * {@code PlayerTracker} represented as a {@code java.util.Map} from player
 * names to maps of stat categories and values, with implementations of primary
 * methods.
 *
 * @convention <pre>
 * $this.rep != null and
 * for all k in keySet($this.rep):
 *   k != null and $this.rep.get(k) != null and
 *   for all s in keySet($this.rep.get(k)):
 *     s != null and $this.rep.get(k).get(s) != null and
 *     $this.rep.get(k).get(s) >= 0
 * </pre>
 * @correspondence <pre>
 * this = domain($this.rep) where for each player p in keySet($this.rep)
 * and stat s, stat(p, s) = $this.rep.get(p).getOrDefault(s, 0)
 * </pre>
 */
public class PlayerTracker1L extends PlayerTrackerSecondary {

    /**
     * Representation of {@code this}.
     */
    private Map<String, Map<String, Integer>> rep;

    /**
     * Creator of initial representation.
     */
    private void createNewRep() {
        this.rep = new HashMap<>();
    }

    /**
     * No-argument constructor.
     */
    public PlayerTracker1L() {
        this.createNewRep();
    }

    @Override
    public final PlayerTracker newInstance() {
        return new PlayerTracker1L();
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(PlayerTracker source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof PlayerTracker1L : ""
                + "Violation of: source is of dynamic type PlayerTracker1L";

        PlayerTracker1L localSource = (PlayerTracker1L) source;
        this.rep = localSource.rep;
        localSource.createNewRep();
    }

    @Override
    public final void addPlayer(String playerName) {
        assert playerName != null : "Violation of: playerName is not null";
        assert !this.rep.containsKey(playerName) : ""
                + "Violation of: playerName is not already in this";

        this.rep.put(playerName, new HashMap<>());
    }

    @Override
    public final void updateStat(String playerName, String stat, int value) {
        assert playerName != null : "Violation of: playerName is not null";
        assert stat != null : "Violation of: stat is not null";
        assert value >= 0 : "Violation of: value >= 0";
        assert this.rep.containsKey(playerName) : ""
                + "Violation of: playerName is in this";

        this.rep.get(playerName).put(stat, value);
    }

    @Override
    public final int getStat(String playerName, String stat) {
        assert playerName != null : "Violation of: playerName is not null";
        assert stat != null : "Violation of: stat is not null";
        assert this.rep.containsKey(playerName) : ""
                + "Violation of: playerName is in this";

        return this.rep.get(playerName).getOrDefault(stat, 0);
    }

    @Override
    public final Set<String> allPlayers() {
        return new HashSet<>(this.rep.keySet());
    }

}
