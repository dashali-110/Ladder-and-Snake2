package ui;

import javafx.scene.Scene;

public class ThemeManager {
    private Scene scene;

    public ThemeManager(Scene scene) {
        this.scene = scene;
    }

    public void apply(String themeName) {
        scene.getStylesheets().clear();
        scene.getStylesheets().add(getClass().getResource("/themes/" + themeName + ".css").toExternalForm());
    }
}