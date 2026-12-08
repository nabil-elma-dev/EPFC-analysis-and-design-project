package counter.tools;

import counter.model.Counter;

import java.util.Observable;
import java.util.Observer;

public class Logger implements Observer {

    @Override
    public void update(Observable o, Object arg) {
        if (o instanceof Counter c && arg instanceof Counter.CounterChangeType type) {
            if (type == Counter.CounterChangeType.NAME_CHANGED) {
                System.out.println("Name changed: " + c.getName());
            } else if (type == Counter.CounterChangeType.VALUE_CHANGED) {
                System.out.println("Value changed: " + c.getValue());
            }
        }
    }
}
