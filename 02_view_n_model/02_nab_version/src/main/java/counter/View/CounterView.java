package counter.View;

import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import counter.Model.Counter;

import java.util.Random;

public class CounterView extends VBox {

    // Containers
    private final HBox secondRow = new HBox();

    // Tools
    private final TextField txtMyCounter = new TextField("My Counter");
    private final Button plus = new Button("+");
    private final Button minus = new Button("-");
    private final Label value = new Label("3");
    private final Label errorMessage = new Label("Trimmed length must be >= 3");

    // Counter Object
    private final Counter counter;

    public CounterView(Counter counter) {
        this.counter = counter;

        myCounterBuilder();
        eventsManager();
        refresh();
    }

    // Containers' builders
    private void myCounterBuilder() {
        this.setPrefSize(400, 200);
        setTxtMyCounter();
        this.getChildren().add(txtMyCounter);
        setErrorMessage();
        this.getChildren().add(errorMessage);
        secondRowBuilder();
        this.getChildren().add(secondRow);
        this.setAlignment(Pos.CENTER);
    }

    private void secondRowBuilder() {
        buttonsSetUp(plus, minus);
        setValue();
        secondRow.getChildren().addAll(minus, value, plus);
        secondRow.setSpacing(20);
        secondRow.setAlignment(Pos.CENTER);
        secondRow.setPadding(new Insets(20,0,0,0));
    }

    // Tools' customization
    private void setTxtMyCounter() {
        txtMyCounter.setPrefWidth(this.getPrefWidth());
    }
    private void buttonsSetUp(Button...buttons) {
        for (Button b : buttons) {
            b.setPrefWidth(50);
        }
    }

    private void setValue() {
        Random randomValue = new Random();
        value.setText(String.valueOf(counter.getValue()));
        value.setTextFill(Color.BLUE);
    }

    private void setErrorMessage() {
        errorMessage.setTextFill(Color.RED);
    }

    private void refresh() {
        minus.setDisable(counter.lowerBoundReached());
        plus.setDisable(counter.upperBoundReached());
        errorMessage.setVisible(!Counter.isValidName(txtMyCounter.getText()));
        errorMessage.setManaged(!Counter.isValidName(txtMyCounter.getText()));
    }


    // Handling events
    private void eventsManager() {
        // Click on "+"
        plus.setOnAction((ActionEvent increment) -> {
            counter.increment();
            value.setText(String.valueOf(counter.getValue()));

            plus.setDisable(counter.upperBoundReached());
            refresh();
        } );

        // Click on "-"
        minus.setOnAction((ActionEvent decrement) -> {
            counter.decrement();
            value.setText(String.valueOf(counter.getValue()));

            minus.setDisable(counter.lowerBoundReached());
            refresh();
        });

        // Type on txtField
        txtMyCounter.setOnKeyTyped((KeyEvent type) -> {
            if (Counter.isValidName(txtMyCounter.getText())) {
                counter.setName(txtMyCounter.getText());
            }
            errorMessage.setVisible(!Counter.isValidName(txtMyCounter.getText().trim()));
            errorMessage.setManaged(!Counter.isValidName(txtMyCounter.getText().trim()));
            refresh();
        });
    }
}
