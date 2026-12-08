import java.util.Observable;
import java.util.Observer;

public class EnglishObserver implements Observer {
    private Model model;
    public EnglishObserver(Model model) {
        this.model = model;
    }

    @Override
    public void update(Observable o, Object arg) {
        System.out.println("Model value has changed to " + model.getValue());
    }
}
