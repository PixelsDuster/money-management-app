import UI.MainUI;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Main extends Application{

    public void start(Stage window){
        window.setTitle("Money Management App");
        window.getIcons().add(new Image(getClass().getResourceAsStream("/Resources/icon.png")));
        window.setWidth(700);
        window.setHeight(500);
        window.setResizable(false);
        window.centerOnScreen();

        Scene view = new Scene(MainUI.getMainLayout());
        view.getStylesheets().add(
            getClass().getResource("/Resources/style.css").toExternalForm()
        );

        window.setScene(view);
        window.show();
    }

    public static void main(String[] args) throws Exception {
        launch(args);
    }
}
