package software.ulpgc.kata3.adapters;

import software.ulpgc.kata3.domain.model.Game;

import java.util.Optional;

final class CsvGameParser {

    Optional<Game> parse(String line) {
        String[] values = line.split(",", -1);

        if (values.length != 4) {
            return Optional.empty();
        }

        String title = values[0].trim();
        String platform = values[1].trim();
        String year = values[2].trim();
        String genre = values[3].trim();

        if (title.isEmpty() || platform.isEmpty()
                || year.isEmpty() || genre.isEmpty()) {
            return Optional.empty();
        }

        try {
            int parsedYear = Integer.parseInt(year);

            if (parsedYear <= 0) {
                return Optional.empty();
            }

            return Optional.of(new Game(
                    title,
                    platform,
                    parsedYear,
                    genre
            ));
        } catch (NumberFormatException e) {
            return Optional.empty();
        }
    }
}