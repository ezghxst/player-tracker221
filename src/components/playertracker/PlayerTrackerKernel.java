package components.playertracker;

import java.util.Set;

import components.standard.Standard;

/**
 * Kernel interface for tracking players and their numeric statistics.
 *
 * @mathmodel type PlayerTrackerKernel is modeled by a finite set of tracked
 *            player names and non-negative integer stat values per player
 * @initially <pre>
 * ():
 *   ensures
 *     this = {}
 * </pre>
 */
public interface PlayerTrackerKernel extends Standard<PlayerTracker> {

    /**
     * Adds {@code playerName} to {@code this} with all tracked stats initialized
     * to zero.
     *
     * @param playerName
     *            the name of the player to add
     * @updates this
     * @requires <pre>
     * playerName is not null and playerName is not already in this
     * </pre>
     * @ensures <pre>
     * this = #this union {playerName} and each stat for playerName is 0
     * </pre>
     */
    void addPlayer(String playerName);

    /**
     * Sets {@code stat} for {@code playerName} to {@code value}.
     *
     * @param playerName
     *            the name of the player whose stat is updated
     * @param stat
     *            the stat category name
     * @param value
     *            the new non-negative stat value
     * @updates this
     * @requires <pre>
     * playerName is not null and stat is not null and value &gt;= 0
     * and playerName is in this
     * </pre>
     * @ensures <pre>
     * this = #this with stat for playerName set to value
     * </pre>
     */
    void updateStat(String playerName, String stat, int value);

    /**
     * Reports {@code value} for {@code stat} of {@code playerName}.
     *
     * @param playerName
     *            the name of the player to query
     * @param stat
     *            the stat category name
     * @return the stat value for {@code playerName}
     * @requires <pre>
     * playerName is not null and stat is not null and playerName is in this
     * </pre>
     * @ensures <pre>
     * getStat = stat value for playerName in this and this is unchanged
     * </pre>
     */
    int getStat(String playerName, String stat);

    /**
     * Reports the set of all player names currently in {@code this}.
     *
     * @return the set of tracked player names
     * @ensures <pre>
     * allPlayers = set of all player names in this and this is unchanged
     * </pre>
     */
    Set<String> allPlayers();

}
