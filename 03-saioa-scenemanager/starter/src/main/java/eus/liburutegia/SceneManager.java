package eus.liburutegia;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;

import java.io.IOException;

public class SceneManager {

    private static Scene scene;

    public static void init(Scene eszena) {
        scene = eszena;
    }

    public static void aldatu(Pantaila pantaila) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                SceneManager.class.getResource(pantaila.getFxml())
        );

        scene.setRoot(loader.load());
    }
}