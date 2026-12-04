package eus.liburutegia;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // 2. saioa: bilaketa-leihoa kargatzen da. 3. saioan SceneManager-ak kudeatuko ditu bi leihoak.
        Scene scene = new Scene(new BorderPane());

        SceneManager.init(scene);

        SceneManager.aldatu(Pantaila.BILAKETA);

        stage.setTitle("Liburutegia");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
