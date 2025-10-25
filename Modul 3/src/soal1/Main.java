package soal1;

import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LinkedList<Dice> diceList = new LinkedList<>();
        int totalValue = 0;

        int numDice = scanner.nextInt();

        for (int i = 0; i < numDice; i++) {
            Dice newDice = new Dice();
            diceList.add(newDice);
        }

        for (int i = 0; i < diceList.size(); i++) {
            int currentValue = diceList.get(i).getValue();

            System.out.println("Dadu ke-" + (i + 1) + " bernilai " + currentValue);
            totalValue += currentValue;
        }

        System.out.println("Total nilai dadu keseluruhan " + totalValue);

        scanner.close();
    }
}