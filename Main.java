import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        primaryStage.setTitle("TechZone Cafe Management System");

        CafeManager model = new CafeManager();
        CafeController controller = new CafeController(model);
        CafeView view = new CafeView(controller, model);

        Scene scene = new Scene(view.asParent(), 650, 500);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}