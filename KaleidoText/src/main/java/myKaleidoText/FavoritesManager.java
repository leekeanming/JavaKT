package myKaleidoText;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import java.util.logging.Level;

public class FavoritesManager {
    private static final String FILE_NAME = "favorites.json";
    private final ObjectMapper mapper = new ObjectMapper()
            .enable(SerializationFeature.INDENT_OUTPUT);
    private static final Logger logger = Logger.getLogger(FavoritesManager.class.getName());

    public List<Favorite> loadFavorites() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();
        try {
            // Read JSON array into List<Favorite>
            return mapper.readValue(file, mapper.getTypeFactory()
                    .constructCollectionType(List.class, Favorite.class));
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to load favorites", e);
            return new ArrayList<>();
        }
    }

    public void saveFavorites(List<Favorite> favorites) {
        try {
            mapper.writeValue(new File(FILE_NAME), favorites);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to save favorites", e);
        }
    }
}
