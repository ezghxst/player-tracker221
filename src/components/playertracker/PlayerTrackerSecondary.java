package components.playertracker;

import java.util.Set;

/**
 * Layered implementations of secondary methods for {@code PlayerTracker}.
 */
public abstract class PlayerTrackerSecondary implements PlayerTracker {

    @Override
    public final double avgStat(String stat) {
        assert stat != null : "Violation of: stat is not null";

        Set<String> players = this.allPlayers();
        double average = 0.0;
        if (!players.isEmpty()) {
            int total = 0;
            for (String player : players) {
                total += this.getStat(player, stat);
            }
            average = (double) total / players.size();
        }
        return average;
    }

    @Override
    public final String highestPlayer(String stat) {
        assert stat != null : "Violation of: stat is not null";

        Set<String> players = this.allPlayers();
        String bestPlayer = "";
        int bestValue = -1;
        for (String player : players) {
            int current = this.getStat(player, stat);
            if (current > bestValue) {
                bestValue = current;
                bestPlayer = player;
            }
        }
        return bestPlayer;
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof PlayerTracker)) {
            return false;
        }
        PlayerTracker other = (PlayerTracker) obj;
        Set<String> thisPlayers = this.allPlayers();
        Set<String> otherPlayers = other.allPlayers();
        if (!thisPlayers.equals(otherPlayers)) {
            return false;
        }
        for (String player : thisPlayers) {
            if (this.getStat(player, "points") != other.getStat(player,
                    "points")) {
                return false;
            }
            if (this.getStat(player, "assists") != other.getStat(player,
                    "assists")) {
                return false;
            }
            if (this.getStat(player, "rebounds") != other.getStat(player,
                    "rebounds")) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int hashCode() {
        final int prime = 31;
        int result = 1;
        Set<String> players = this.allPlayers();
        result = prime * result + players.hashCode();
        for (String player : players) {
            result = prime * result + this.getStat(player, "points");
            result = prime * result + this.getStat(player, "assists");
            result = prime * result + this.getStat(player, "rebounds");
        }
        return result;
    }

    @Override
    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        Set<String> players = this.allPlayers();
        int count = 0;
        for (String player : players) {
            sb.append(player).append(": [pts=")
                    .append(this.getStat(player, "points")).append(", ast=")
                    .append(this.getStat(player, "assists")).append(", reb=")
                    .append(this.getStat(player, "rebounds")).append("]");
            count++;
            if (count < players.size()) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }

}
