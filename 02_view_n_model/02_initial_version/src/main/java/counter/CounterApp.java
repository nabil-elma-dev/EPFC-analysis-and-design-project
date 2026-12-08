package counter;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.Random;

public class CounterApp extends Application {
    public static final int MAX_VALUE = 3;
    private static final int NAME_MIN_LENGTH = 3;

    private int value = new Random().nextInt(-MAX_VALUE, MAX_VALUE + 1);
    private final Label lblValue = new Label();
    private final Button btnPlus = new Button("+");
    private final Button btnMinus = new Button("-");
    private final Label errName = new Label();
    private final TextField txtName = new TextField();

    @Override
    public void start(Stage stage) {
        VBox root = layoutControls();
        addListeners();


        // initial refresh
        refresh();

        Scene scene = new Scene(root);
        stage.setTitle("Counter");
        stage.setScene(scene);
        stage.show();
    }

    private VBox layoutControls() {
        VBox root = new VBox();
        root.setPadding(new Insets(10));
        root.setAlignment(Pos.CENTER);
        root.setFillWidth(false);
        root.getChildren().add(configCounterBox());
        return root;
    }

    private VBox configCounterBox() {
        VBox counterBox = new VBox();
        counterBox.setPadding(new Insets(10));
        counterBox.setBorder(Border.stroke(Color.BLACK));
        counterBox.setSpacing(10);

        VBox textBox = configTextBox();
        HBox buttonsBox = configButtonsBox();

        counterBox.getChildren().addAll(textBox, buttonsBox);
        return counterBox;
    }

    private VBox configTextBox() {
        VBox textBox = new VBox();
        textBox.setAlignment(Pos.CENTER);
        configTextFieldAndErrorLabels();
        textBox.getChildren().addAll(txtName, errName);
        return textBox;
    }

    private void configTextFieldAndErrorLabels() {
        txtName.setText("My Counter");
        txtName.setAlignment(Pos.CENTER);
        txtName.setMaxWidth(170);

        errName.setText("Trimmed length must be >= 3");
        errName.setVisible(false);
        errName.setManaged(false);   // demande à JFX de l'ignorer => il ne prend plus de place visuellement
        errName.setTextFill(Color.INDIANRED);
    }

    private HBox configButtonsBox() {
        HBox buttonsBox = new HBox();
        buttonsBox.setSpacing(10);
        configLabelValue();
        configButtons();
        buttonsBox.getChildren().addAll(btnMinus, lblValue, btnPlus);
        return buttonsBox;
    }

    private void configLabelValue() {
        lblValue.setPrefWidth(50);
        lblValue.setAlignment(Pos.CENTER);
        // lblValue.setFont(Font.font(Font.getDefault().getName(), FontWeight.BOLD, 18));
        // Alternative avec les styles CSS
        lblValue.setStyle("-fx-font-weight: bold; -fx-font-size: 18");
    }

    private void configButtons() {
        btnPlus.setText("+");
        btnPlus.setPrefWidth(50);

        btnMinus.setText("-");
        btnMinus.setPrefWidth(50);
    }

    private void addListeners() {
        btnPlus.setOnAction(e -> {
            value = Math.min(MAX_VALUE, ++value);
            refresh();
        });

        btnMinus.setOnAction(e -> {
            value = Math.max(-MAX_VALUE, --value);
            refresh();
        });

        txtName.setOnKeyTyped(e -> refresh());
    }

    private void refresh() {
        // valide le nom
        boolean isInvalid = txtName.getText().trim().length() < NAME_MIN_LENGTH;
        errName.setVisible(isInvalid);
        errName.setManaged(isInvalid);

        // détermine l'état des boutons
        btnMinus.setDisable(isInvalid || value == -MAX_VALUE);
        btnPlus.setDisable(isInvalid || value == MAX_VALUE);

        // affiche la valeur du compteur
        lblValue.setText(String.valueOf(value));
    }

    public static void main(String[] args) {
        launch();
    }
}