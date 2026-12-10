package counter.model;

import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.ReadOnlyStringProperty;
import javafx.beans.property.ReadOnlyStringWrapper;

import java.lang.classfile.instruction.ReturnInstruction;
import java.util.Objects;
import java.util.Observable;
import java.util.Random;

public class Counter {

    public static final int MAX_VALUE = 3;
    private static final int NAME_MIN_LENGTH = 3;

    public static boolean isValidName(String name) {
        return name != null && name.trim().length() >= NAME_MIN_LENGTH;
    }

    private final ReadOnlyIntegerWrapper value = new ReadOnlyIntegerWrapper();
    private final ReadOnlyStringWrapper name = new ReadOnlyStringWrapper();

    public Counter(String name) {
        setName(name);
        setValue(new Random().nextInt(-MAX_VALUE, MAX_VALUE + 1));
    }

    public ReadOnlyIntegerProperty valueProperty() {
        return value.getReadOnlyProperty();
    }

    public int getValue() {
        return value.getValue();
    }

    private void setValue(int value) {
        this.value.setValue(value);
    }

    public void increment() {
        setValue(Math.min(MAX_VALUE, this.getValue() + 1));
    }

    public void decrement() {
        setValue((Math.max(-MAX_VALUE, this.getValue() - 1)));
    }

    public boolean isMin() {
        return value.getValue() == -MAX_VALUE;
    }

    public boolean isMax() {
        return value.getValue() == MAX_VALUE;
    }

    public String getName() {
        return name.getValue();
    }

    public ReadOnlyStringProperty nameProperty() {
        return name.getReadOnlyProperty();
    }

    public final void setName(String name) {
        if (!isValidName(name)) throw new IllegalArgumentException("error length of : " + name);
        this.name.setValue(name);
    }
}
