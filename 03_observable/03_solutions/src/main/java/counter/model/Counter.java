package counter.model;

import java.util.Objects;
import java.util.Observable;
import java.util.Random;

public class Counter extends Observable {
    public enum CounterChangeType {
        VALUE_CHANGED, NAME_CHANGED
    }

    public static final int MAX_VALUE = 3;
    private static final int NAME_MIN_LENGTH = 3;

    public static boolean isValidName(String name) {
        return name != null && name.trim().length() >= NAME_MIN_LENGTH;
    }

    private int value;
    private String name;

    public Counter(String name) {
        setName(name);
        setValue(new Random().nextInt(-MAX_VALUE, MAX_VALUE + 1));
    }

    public int getValue() {
        return value;
    }

    private void setValue(int value) {
        if (value != this.value) {
            this.value = value;
            notifyObservers(CounterChangeType.VALUE_CHANGED);
        }
    }

    public void increment() {
        setValue(Math.min(MAX_VALUE, value + 1));
    }

    public void decrement() {
        setValue(Math.max(-MAX_VALUE, value - 1));
    }

    public boolean isMin() {
        return value == -MAX_VALUE;
    }

    public boolean isMax() {
        return value == MAX_VALUE;
    }

    public String getName() {
        return name;
    }

    public final void setName(String name) {
        if (!isValidName(name)) throw new IllegalArgumentException("error length of : " + name);
        if (!Objects.equals(this.name, name)) {
            this.name = name;
            notifyObservers(CounterChangeType.NAME_CHANGED);
        }
    }

    private void notifyObservers(CounterChangeType type) {
        setChanged();
        super.notifyObservers(type);
    }
}
