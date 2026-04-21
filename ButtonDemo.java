import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class ButtonDemo extends Application {

    @Override
    public void start(Stage stage) {
        // Create buttons
        Button redBtn = new Button("Red");
        Button greenBtn = new Button("Green");

        // Action for RED button
        redBtn.setOnAction(e -> {
            greenBtn.setStyle("-fx-background-color: red;");
            System.out.println("Red button clicked");
        });

        // Action for GREEN button
        greenBtn.setOnAction(e -> {
            redBtn.setStyle("-fx-background-color: green;");
            System.out.println("Green button clicked");
        });

        // Layout
        HBox root = new HBox(20, redBtn, greenBtn);

        // Scene
        Scene scene = new Scene(root, 300, 150);
        stage.setScene(scene);
        stage.setTitle("Button Color Change");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}