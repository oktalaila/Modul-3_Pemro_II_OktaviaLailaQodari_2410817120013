package soal1;

import java.util.Random;

public class Dice {
    private int value;

    public Dice() {
        this.randomizeValue();
    }

    private void randomizeValue() {
        this.value = new Random().nextInt(6) + 1;
    }

    public int getValue() {
        return this.value;
    }
}