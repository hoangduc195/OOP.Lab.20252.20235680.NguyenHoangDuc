import java.util.Scanner;

public class DaysOfMonth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String monthInput;
        int year = -1;
        int month = -1;

        while (true) {
            System.out.print("Enter month (Name, Abbreviation, or Number): ");
            monthInput = sc.nextLine().trim();
            month = getMonthNumber(monthInput);

            System.out.print("Enter year (e.g., 2026): ");
            if (sc.hasNextInt()) {
                year = sc.nextInt();
                sc.nextLine(); 
            } else {
                sc.nextLine(); 
                System.out.println("Invalid year. Please enter again.");
                continue;
            }

            if (month != -1 && year >= 0) {
                break;
            } else {
                System.out.println("Invalid month/year. Please enter again.");
            }
        }

        int days = calculateDays(month, year);
        System.out.println("Number of days: " + days);
        sc.close();
    }

    public static int getMonthNumber(String input) {
        input = input.toLowerCase();
        if (input.equals("january") || input.equals("jan.") || input.equals("jan") || input.equals("1")) return 1;
        if (input.equals("february") || input.equals("feb.") || input.equals("feb") || input.equals("2")) return 2;
        if (input.equals("march") || input.equals("mar.") || input.equals("mar") || input.equals("3")) return 3;
        if (input.equals("april") || input.equals("apr.") || input.equals("apr") || input.equals("4")) return 4;
        if (input.equals("may") || input.equals("5")) return 5;
        if (input.equals("june") || input.equals("jun.") || input.equals("jun") || input.equals("6")) return 6;
        if (input.equals("july") || input.equals("jul.") || input.equals("jul") || input.equals("7")) return 7;
        if (input.equals("august") || input.equals("aug.") || input.equals("aug") || input.equals("8")) return 8;
        if (input.equals("september") || input.equals("sep.") || input.equals("sep") || input.equals("9")) return 9;
        if (input.equals("october") || input.equals("oct.") || input.equals("oct") || input.equals("10")) return 10;
        if (input.equals("november") || input.equals("nov.") || input.equals("nov") || input.equals("11")) return 11;
        if (input.equals("december") || input.equals("dec.") || input.equals("dec") || input.equals("12")) return 12;
        return -1;
    }

    public static int calculateDays(int month, int year) {
        switch (month) {
            case 1, 3, 5, 7, 8, 10, 12: return 31;
            case 4, 6, 9, 11: return 30;
            case 2:
                if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                    return 29; 
                } else {
                    return 28;
                }
            default: return 0;
        }
    }
}