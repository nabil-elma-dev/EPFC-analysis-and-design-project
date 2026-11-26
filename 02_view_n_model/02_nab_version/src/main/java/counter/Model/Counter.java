package counter.Model;

import java.util.Random;

public class Counter {
    public static final int ORIGIN = -3;
    public static final int BOUND = 4;
    public static final int MIN_LENGTH = 3;

    private int value;
    private String name;

    public Counter(String name) {
        this.value = new Random().nextInt(ORIGIN, BOUND);
        this.name = name;
    }

    public int getValue() {
        return value;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void increment() {
        this.value += 1;
    }
    public void decrement() {
        this.value -= 1;
    }

    public boolean upperBoundReached() {
        return this.value == BOUND - 1;
    }

    public boolean lowerBoundReached() {
        return this.value == ORIGIN;
    }

    public static boolean isValidName(String name) {
        return name.trim().length() >= MIN_LENGTH;
    }
}