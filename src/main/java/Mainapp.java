import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.web.WebView;
import javafx.stage.Stage;

import java.net.URL;

public class Mainapp extends Application {

    @Override
    public void start(Stage stage) {
        WebView webView = new WebView();

        URL mapURL = getClass().getResource("/HTMLfile.html");
        if (mapURL != null) {
            webView.getEngine().load(mapURL.toExternalForm());
        } else {
            webView.getEngine().loadContent("<h1>Map not found</h1>");
        }

        Scene mapscene = new Scene(webView, 800, 600);
        stage.setTitle("Map");
        stage.setScene(mapscene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
