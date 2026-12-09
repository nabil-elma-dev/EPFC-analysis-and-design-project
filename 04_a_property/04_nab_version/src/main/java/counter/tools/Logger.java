package counter.tools;

import counter.model.Counter;

import java.util.Observable;
import java.util.Observer;

public class Logger implements Observer {
    @Override
    public void update(Observable o, Object arg) {
        if (!(o instanceof Counter) || !(arg instanceof Counter.CounterChangeType))
            return;
        Counter counter = (Counter) o;
        Counter.CounterChangeType type = (Counter.CounterChangeType) arg;
        System.out.printf("%s: ", type);
        switch (type) {
            case NAME_CHANGED -> System.out.println(counter.getName());
            case VALUE_CHANGED -> System.out.println(counter.getValue());
        }
    }
}
