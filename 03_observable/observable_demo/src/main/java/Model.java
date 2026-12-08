import java.util.Observable;

public class Model extends Observable {
    private int value = 0;
    public void setValue(int value) {
        if(this.value != value) {
            this.value = value;
            this.setChanged();
            this.notifyObservers();
        }
    }
    public int getValue() {
        return value;
    }
}
