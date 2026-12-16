import java.util.Arrays;

public class CaseInsensitiveLeaderboard {
    static void rankPlayers(String[] players, int[] scores) {
        if (players.length != scores.length) {
            throw new IllegalArgumentException("Array lengths must match");
        }

        Integer[] indices = new Integer[players.length];
        for (int i = 0; i < indices.length; i++) {
            indices[i] = i;
        }

        Arrays.sort(indices, (a, b) -> {
            int scoreOrder = Integer.compare(scores[b], scores[a]);
            if (scoreOrder != 0) {
                return scoreOrder;
            }
            return players[a].compareToIgnoreCase(players[b]);
        });

        String[] sortedPlayers = new String[players.length];
        for (int i = 0; i < indices.length; i++) {
            sortedPlayers[i] = players[indices[i]];
        }

        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {
        String[] players = {"John", "alice", "Bob", "ALICE"};
        int[] scores = {90, 100, 90, 100};

        rankPlayers(players, scores);
        System.out.println(Arrays.toString(players));
        System.out.println(Arrays.toString(scores));
    }
}
