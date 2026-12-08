import java.util.Observable;
import java.util.Observer;

public class FrenchObserver implements Observer {
    private Model model;
    public FrenchObserver(Model model) {
        this.model = model;
    }

    @Override
    public void update(Observable o, Object arg) {
        System.out.println("La valeur du modèle a changé vers " + model.getValue());
    }
}
