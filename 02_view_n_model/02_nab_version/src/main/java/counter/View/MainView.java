package counter.View;

import javafx.scene.layout.VBox;
import counter.Model.Counter;

public class MainView extends VBox {

    private Counter counter;

    public MainView(Counter counter) {
        this.counter = counter;
        getChildren().add(new CounterView(counter));
    }
}
