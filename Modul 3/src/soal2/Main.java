package soal2;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Country> countries = new LinkedList<>();

        HashMap<Integer, String> months = new HashMap<>();
        months.put(1, "Januari");
        months.put(2, "Februari");
        months.put(3, "Maret");
        months.put(4, "April");
        months.put(5, "Mei");
        months.put(6, "Juni");
        months.put(7, "Juli");
        months.put(8, "Agustus");
        months.put(9, "September");
        months.put(10, "Oktober");
        months.put(11, "November");
        months.put(12, "Desember");

        int numCountries = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < numCountries; i++) {
            String name = scanner.nextLine();
            String leadershipType = scanner.nextLine();
            String leaderName = scanner.nextLine();

            if (leadershipType.equalsIgnoreCase("monarki")) {
                countries.add(new Country(name, leadershipType, leaderName, 0, 0, 0));
            } else {
                int day = Integer.parseInt(scanner.nextLine());
                int month = Integer.parseInt(scanner.nextLine());
                int year = Integer.parseInt(scanner.nextLine());
                countries.add(new Country(name, leadershipType, leaderName, day, month, year));
            }
        }

        for (Country country : countries) {
            String formattedLeadershipType;

            switch (country.getLeadershipType().toLowerCase()) {
                case "presiden":
                    formattedLeadershipType = "Presiden";
                    break;
                case "monarki":
                    formattedLeadershipType = "Raja";
                    break;
                case "perdana menteri":
                    formattedLeadershipType = "Perdana Menteri";
                    break;
                default:
                    formattedLeadershipType = country.getLeadershipType();
                    break;
            }

            System.out.print("Negara " + country.getName() + " mempunyai " + formattedLeadershipType + " bernama " + country.getLeaderName());

            if (!country.getLeadershipType().equalsIgnoreCase("monarki")) {
                String monthName = months.get(country.getIndependenceMonth());
                System.out.println("\nDeklarasi Kemerdekaan pada Tanggal " + country.getIndependenceDay() + " " + monthName + " " + country.getIndependenceYear());
            } else {
                System.out.println();
            }
        }

        scanner.close();
    }
}