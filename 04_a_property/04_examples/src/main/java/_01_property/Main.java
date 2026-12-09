package _01_property;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ReadOnlyIntegerProperty;
import javafx.beans.value.ChangeListener;

public class Main {
    public static void main(String[] args) {
        //Création du modèle
        Model model = new Model();

        // Valeur de départ des propriétés
        System.out.println("model.getAnyValue() : " + model.getAnyValue());
        System.out.println("model.getPositiveValue() : " + model.getPositiveValue());
        System.out.println("model.getWrongPositiveValue() : " + model.getWrongPositiveValue() + "\n");

        // On référence les 3 propriétés du modèle dans des objets locaux
        IntegerProperty intProperty1 = model.anyValueProperty();

        // La ligne suivante ne compile pas car positiveValueProperty() retourne une ReadOnlyIntegerProperty
        // IntegerProperty intProperty2 = model.positiveValueProperty();

        // Par contre, on peut assigner model.positiveValProperty() à une ReadOnlyIntegerProperty
        ReadOnlyIntegerProperty intProperty2 = model.positiveValueProperty();

        IntegerProperty intProperty3 = model.wrongPositiveValueProperty();

        // Création d'un ChangeListener (interface fonctionnelle => on donne la lambda pour la méthode changed)
        ChangeListener<Number> changeListener = (obs, oldValue, newValue) ->
                System.out.println("Modification de : " + obs + " - oldval : " + oldValue + ", newval : " + newValue);

        // On associe le listener aux 3 propriétés
        intProperty1.addListener(changeListener);
        intProperty2.addListener(changeListener);
        intProperty3.addListener(changeListener);

        // Modification de intProperty1
        System.out.println("intProperty1.setValue(7);");
        intProperty1.setValue(7);

        // La propriété anyValue du modèle est modifiée
        System.out.println("model.getAnyValue() : "+ model.getAnyValue() + "\n");

        System.out.println("Modification directe : model.setAnyValue(-5);");
        model.setAnyValue(-5);
        System.out.println("model.getAnyValue() : "+ model.getAnyValue() + "\n");

        // La ligne suivante ne compile pas car intProperty2 est une ReadOnlyIntegerProperty
        // intProperty2.setValue(7);

        // Grâce au ReadOnlyIntegerWrapper, un cast vers IntegerProperty échoue aussi à l'exécution
        // (la vue readonly n'est pas le wrapper) :
        // ((IntegerProperty) intProperty2).setValue(7); // ClassCastException

        // Il faut utiliser le setter de model
        System.out.println("model.setPositiveValue(7);");
        model.setPositiveValue(7);
        System.out.println("model.getPositiveValue() : "+ model.getPositiveValue() + "\n");

        try {
            // On essaie avec une valeur négative pour positiveValue
            System.out.println("model.setPositiveValue(-4);");
            model.setPositiveValue(-4);
        } catch (RuntimeException e) {
            System.out.println("Exception déclenchée par model : " + e);
            System.out.println("model.getPositiveValue() : "+ model.getPositiveValue() + "\n");
        }

        try {
            // On essaie avec une valeur négative pour wrongPositiveValue
            System.out.println("model.setWrongPositiveValue(-4);");
            model.setWrongPositiveValue(-4);
        } catch (RuntimeException e) {
            System.out.println("Exception déclenchée par model : " + e);
            System.out.println("model.getWrongPositiveValue() : "+ model.getWrongPositiveValue() + "\n");
        }

        System.out.println("intProperty3.setValue(-4);");
        intProperty3.setValue(-4);
        System.out.println("model.getWrongPositiveValue() : "+ model.getWrongPositiveValue() + "\n");

        System.out.println("ERREUR : les specs du modèle ne sont plus respectées ! (wrongPositiveValue contient une valeur négative)");

    }
}
