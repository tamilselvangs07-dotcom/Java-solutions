import java.util.Arrays;
import java.util.Comparator;

public class Leaderboard {

    public static void rankPlayers(String[] players, int[] scores) {
        if (players.length != scores.length) {
            throw new IllegalArgumentException(
                "Players and scores must have the same length"
            );
        }

        Integer[] indexes = new Integer[players.length];

        for (int i = 0; i < indexes.length; i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes, new Comparator<Integer>() {
            @Override
            public int compare(Integer first, Integer second) {
                int scoreOrder =
                    Integer.compare(scores[second], scores[first]);

                if (scoreOrder != 0) {
                    return scoreOrder;
                }

                return String.CASE_INSENSITIVE_ORDER.compare(
                    players[first],
                    players[second]
                );
            }
        });

        String[] sortedPlayers = new String[players.length];

        for (int i = 0; i < indexes.length; i++) {
            sortedPlayers[i] = players[indexes[i]];
        }

        System.arraycopy(sortedPlayers, 0, players, 0, players.length);
    }

    public static void main(String[] args) {
        String[] players = {"Zebra", "alpha", "Bravo", "ALPHA"};
        int[] scores = {90, 100, 90, 100};

        rankPlayers(players, scores);

        System.out.println("Players: " + Arrays.toString(players));
        System.out.println("Scores: " + Arrays.toString(scores));
    }
}