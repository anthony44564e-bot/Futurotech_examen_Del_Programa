import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) {
        // Layout tipo tabla
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);
        grid.setStyle("-fx-padding: 20; -fx-background-color: #f0f4f8;");

        // Elementos
        Label lblTitle = new Label("Bienvenido a la App JavaFX");
        lblTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label lblName = new Label("Nombre:");
        TextField txtName = new TextField();
        txtName.setPromptText("Escribe tu nombre...");

        Button btnAceptar = new Button("Aceptar");
        btnAceptar.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-padding: 8 15; -fx-background-radius: 8;");

        Label lblMensaje = new Label();

        // Acción del botón
        btnAceptar.setOnAction(e -> {
            String nombre = txtName.getText();
            if (nombre.isEmpty()) {
                lblMensaje.setText("Por favor escribe tu nombre.");
            } else {
                lblMensaje.setText("¡Hola, " + nombre + "! Bienvenido a JavaFX 😃");
            }
        });

        // Posicionamiento en la grilla
        grid.add(lblTitle, 0, 0, 2, 1);
        grid.add(lblName, 0, 1);
        grid.add(txtName, 1, 1);
        grid.add(btnAceptar, 1, 2);
        grid.add(lblMensaje, 0, 3, 2, 1);

        // Escena
        Scene scene = new Scene(grid, 400, 250);
        stage.setTitle("App JavaFX");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
