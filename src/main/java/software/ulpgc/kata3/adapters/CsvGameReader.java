package software.ulpgc.kata3.adapters;

import software.ulpgc.kata3.domain.model.Game;
import software.ulpgc.kata3.domain.model.GameDataset;
import software.ulpgc.kata3.ports.GameReader;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvGameReader implements GameReader {

    private static final String[] EXPECTED_HEADER = {
            "title", "platform", "year", "genre"
    };

    private final CsvGameParser parser = new CsvGameParser();

    @Override
    public GameDataset read(InputStream input, String source) throws IOException {
        BufferedReader reader = new BufferedReader(
                new InputStreamReader(input, StandardCharsets.UTF_8)
        );

        String header = reader.readLine();

        if (!isValidHeader(header)) {
            throw new IOException("Invalid CSV header");
        }

        List<Game> games = new ArrayList<>();
        int discardedGames = 0;
        String line;

        while ((line = reader.readLine()) != null) {
            var game = parser.parse(line);

            if (game.isPresent()) {
                games.add(game.get());
            } else {
                discardedGames++;
            }
        }

        return new GameDataset(
                source,
                games.size(),
                discardedGames,
                games
        );
    }

    private boolean isValidHeader(String header) {
        if (header == null) {
            return false;
        }

        String[] columns = header.replace("\uFEFF", "")
                .split(",", -1);

        if (columns.length != EXPECTED_HEADER.length) {
            return false;
        }

        for (int i = 0; i < columns.length; i++) {
            if (!EXPECTED_HEADER[i].equals(columns[i].trim())) {
                return false;
            }
        }

        return true;
    }
}