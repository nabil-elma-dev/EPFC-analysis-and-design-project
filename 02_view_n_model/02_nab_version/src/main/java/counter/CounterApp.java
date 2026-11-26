package counter;

import counter.Model.Counter;
import counter.View.CounterView;
import counter.View.MainView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CounterApp extends Application {

    Counter counter = new Counter("My counter");
    // Start and Launch
    @Override
    public void start(Stage stage) {
        MainView mv = new MainView(counter);
        Scene scene = new Scene(mv);
        stage.setTitle("Counter");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }


}