package counter.view;

import counter.model.Counter;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;

public class MainView extends VBox {
    public MainView(Counter model) {
        setPadding(new Insets(10));
        setAlignment(Pos.CENTER);
        setFillWidth(false);
        getChildren().add(new CounterView(model));
    }
}
