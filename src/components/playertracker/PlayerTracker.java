package components.playertracker;

/**
 * Enhanced interface for {@code PlayerTrackerKernel} providing aggregate and
 * comparison operations layered over kernel methods.
 */
public interface PlayerTracker extends PlayerTrackerKernel {

    /**
     * Reports the arithmetic mean of {@code stat} across all tracked players,
     * or {@code 0.0} if no players are tracked.
     *
     * @param stat
     *            the stat category name to average
     * @return the average value of {@code stat} across all players
     * @requires <pre>
     * stat is not null
     * </pre>
     * @ensures <pre>
     * avgStat = (if |this| = 0 then 0.0
     *            else (sum over p in this of stat(p)) / |this|)
     * and this is unchanged
     * </pre>
     */
    double avgStat(String stat);

    /**
     * Reports the name of the player with the highest value for {@code stat},
     * or an empty string if no players are tracked.
     *
     * @param stat
     *            the stat category name to compare
     * @return the player name with the maximum {@code stat} value, or {@code ""}
     *         if {@code this} is empty
     * @requires <pre>
     * stat is not null
     * </pre>
     * @ensures <pre>
     * highestPlayer = (if |this| = 0 then ""
     *                 else player p in this maximizing stat(p))
     * and this is unchanged
     * </pre>
     */
    String highestPlayer(String stat);

}
