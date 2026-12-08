package counter.view;

import counter.model.Counter;
import counter.tools.Logger;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Border;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.Observable;
import java.util.Observer;

public class CounterView extends VBox implements Observer {
    private final Counter counter;

    private final Label lblValue = new Label();
    private final Button btnPlus = new Button("+");
    private final Button btnMinus = new Button("-");
    private final Label errName = new Label();
    private final TextField txtName = new TextField();
    private final Logger log = new Logger();

    private boolean isValidName = true;

    public CounterView(Counter counter) {
        this.counter = counter;

        // CounterView can observe changes in the counter and adapt itself accordingly.
        counter.addObserver(this);
        counter.addObserver(log);

        this.getChildren().add(layoutControls());
        addListeners();
        refresh();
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
        txtName.setText(counter.getName());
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
//        lblValue.setFont(Font.font(Font.getDefault().getName(), FontWeight.BOLD, 18));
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
            counter.increment();
        });

        btnMinus.setOnAction(e -> {
            counter.decrement();
        });

        txtName.setOnKeyTyped(e -> {
            isValidName = Counter.isValidName(txtName.getText());

            if (isValidName) {
                counter.setName(txtName.getText());
            }

            errName.setVisible(!isValidName);
            errName.setManaged(!isValidName);
            manageButtons();
        });
    }

    private void refresh() {
        lblValue.setText(String.valueOf(counter.getValue()));
    }

    private void manageButtons() {
        btnMinus.setDisable(minusDisabled());
        btnPlus.setDisable(plusDisabled());
    }

    private boolean minusDisabled() {
        return !isValidName || counter.isMin();
    }

    private boolean plusDisabled() {
        return !isValidName || counter.isMax();
    }

    // update method (contract with Observer interface);
    @Override
    public void update(Observable o, Object arg) {
        if(arg == Counter.CounterChangeType.VALUE_CHANGED) {
            lblValue.setText(String.valueOf(counter.getValue()));
        }
        manageButtons();
    }
}
