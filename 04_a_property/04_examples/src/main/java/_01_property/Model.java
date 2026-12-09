package _01_property;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.property.ReadOnlyIntegerWrapper;
import javafx.beans.property.SimpleIntegerProperty;

class Model {
    // Simple : propriété mutable, exposée telle quelle au client
    private final IntegerProperty anyValue = new SimpleIntegerProperty();

    // Wrapper : on écrit via le wrapper ; on expose une vue readonly distincte
    private final ReadOnlyIntegerWrapper positiveValue = new ReadOnlyIntegerWrapper();

    // Simple exposé en IntegerProperty = erreur de conception (voir wrongPositiveValueProperty)
    private final IntegerProperty wrongPositiveValue = new SimpleIntegerProperty();

    public int getAnyValue() {
        return anyValue.get();
    }

    /*
    On fournit un accès à anyValue => le code client peut modifier la valeur comme il l'entend
     */
    public IntegerProperty anyValueProperty() {
        return anyValue;
    }

    public void setAnyValue(int anyValue) {
        this.anyValue.set(anyValue);
    }

    public int getPositiveValue() {
        return positiveValue.get();
    }

    /*
    Encapsulation : getReadOnlyProperty() renvoie une vue en lecture seule distincte.
    Le client ne peut pas caster pour retrouver le wrapper et appeler set(...).
     */
    public ReadOnlyIntegerProperty positiveValueProperty() {
        return positiveValue.getReadOnlyProperty();
    }

    // PRE : positiveValue >= 0
    public void setPositiveValue(int positiveValue) {
        if (positiveValue < 0)
            throw new RuntimeException("Try to put negative value for positiveValue : " + positiveValue);
        this.positiveValue.set(positiveValue);
    }

    public int getWrongPositiveValue() {
        return wrongPositiveValue.get();
    }

    /*
    Erreur de conception : en permettant un accès direct à la propriété, le code client peut modifier
    la valeur sans passer par le setter => peut fournir une valeur négative (contrairement aux specs).
    Même « return (ReadOnlyIntegerProperty) wrongPositiveValue » resterait contournable par un cast.
     */
    public IntegerProperty wrongPositiveValueProperty() {
        return wrongPositiveValue;
    }

    // PRE : positiveVal >= 0
    public void setWrongPositiveValue(int positiveVal) {
        if (positiveVal < 0)
            throw new RuntimeException("Try to put negative value for wrongPositiveValue : " + positiveVal);
        this.wrongPositiveValue.set(positiveVal);
    }
}
