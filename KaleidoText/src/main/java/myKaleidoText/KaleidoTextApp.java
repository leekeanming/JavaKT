package myKaleidoText;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.util.List;

public class KaleidoTextApp extends Application {
    private TextField inputField;
    private Label outputLabel;
    private ComboBox<String> transformBox;
    private ListView<Favorite> favoritesList;
    private final FavoritesManager favManager = new FavoritesManager();

    @Override
    public void start(Stage stage) {
        // UI Elements
        inputField = new TextField();
        outputLabel = new Label();
        Button saveFavBtn = new Button("Add to Favorites");
        favoritesList = new ListView<>();

        // Populate transform options (e.g. in a ComboBox)
        transformBox = new ComboBox<>();
        transformBox.getItems().addAll(Transformations.AVAILABLE.keySet());
        transformBox.getSelectionModel().selectFirst();

        // Live preview: update output whenever input or selection changes
        inputField.textProperty().addListener((obs,oldVal, newVal) ->
            updateOutput(transformBox.getValue(), newVal));
        transformBox.setOnAction(e -> updateOutput(transformBox.getValue(), inputField.getText()));

        // Keyboard shortcuts (R, M, T, U, L as example)
        Scene scene = new Scene(new VBox(10, inputField, transformBox, outputLabel, saveFavBtn, favoritesList), 400, 300);
        scene.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.R) transformBox.setValue("Reverse");
            if (e.getCode() == KeyCode.M) transformBox.setValue("Mirror");
            if (e.getCode() == KeyCode.T) transformBox.setValue("Rotate");
            if (e.getCode() == KeyCode.U) transformBox.setValue("Uppercase");
            if (e.getCode() == KeyCode.L) transformBox.setValue("Lowercase");
            // Update output after shortcut
            updateOutput(transformBox.getValue(), inputField.getText());
        });

        // Load favorites and show them
        List<Favorite> favorites = favManager.loadFavorites();
        favoritesList.getItems().addAll(favorites);

        // Adding a new favorite
        saveFavBtn.setOnAction(e -> {
            String name = transformBox.getValue();
            String text = inputField.getText();
            Favorite fav = new Favorite(name, text);
            favoritesList.getItems().add(fav);
            favManager.saveFavorites(favoritesList.getItems());
        });

        // Clicking a favorite sets the input and transform
        favoritesList.setOnMouseClicked(e -> {
            Favorite fav = favoritesList.getSelectionModel().getSelectedItem();
            if (fav != null) {
                inputField.setText(fav.inputText());
                transformBox.setValue(fav.transformName());
            }
        });

        stage.setTitle("KaleidoText");
        stage.setScene(scene);
        stage.show();

        // Initial output
        updateOutput(transformBox.getValue(), inputField.getText());
    }

    private void updateOutput(String transformName, String text) {
        TextTransformer func = Transformations.AVAILABLE.get(transformName);
        if (func != null) {
            outputLabel.setText(func.transform(text == null ? "" : text));
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
