package software.ulpgc.kata3.domain.model;

import java.util.List;

public record GameDataset(
        String source,
        int totalGames,
        int discardedGames,
        List<Game> games
) {
    public GameDataset {
        games = List.copyOf(games);
    }
}