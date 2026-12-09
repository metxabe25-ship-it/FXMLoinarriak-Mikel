package eus.liburutegia;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.io.IOException;

public class SceneManager {
    private static Scene scene;

    // Aldaketak

    public static void init(Scene scene) {
        SceneManager.scene = scene;
    }

    public static Object aldatu(Pantaila pantaila)
            throws IOException {

        FXMLLoader loader = new FXMLLoader(
                SceneManager.class.getResource(pantaila.getFxml())
        );

        Parent root = loader.load();

        scene.setRoot(root);

        return loader.getController();
    }
}
