public class Main {
    public static void main(String[] args) {
        // Задача 1
        System.out.println("\nЗадача 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        // Задача 2
        System.out.println("\nЗадача 2");
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        // Задача 3
        System.out.println("\nЗадача 3");
        for (int i = 0; i <= 17; i += 2) {
            System.out.println(i);
        }

        // Задача 4
        System.out.println("\nЗадача 4");
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }

        // Задача 5
        System.out.println("\nЗадача 5");
        for (int year = 1904; year <= 2096; year += 4) {
            System.out.println(year + " год является високосным");
        }

        // Задача 6
        System.out.println("\nЗадача 6");
        for (int i = 7; i <= 98; i += 7) {
            System.out.println(i);
        }

        // Задача 7
        System.out.println("\nЗадача 7");
        for (int i = 1; i <= 512; i *= 2) {
            System.out.println(i);
        }

        // Задача 8
        System.out.println("\nЗадача 8");
        for (int i = 1; i <= 12; i++) {
            System.out.println("Месяц " + i + ", сумма накоплений равна " + 29000 * i + " рублей");
        }

        // Задача 9
        System.out.println("\nЗадача 9");
        float amountSavings = 0;
        double precent;
        for (int i = 1; i <= 12; i++) {
            amountSavings += 29000 * i;
            precent = amountSavings * 0.01;
            amountSavings += precent;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + amountSavings + " рублей");
        }

        // Задача 10
        System.out.println("\nЗадача 10");
        for (int i = 1; i <= 10; i++) {
            System.out.println("2*" + i + "=" + 2*i);
        }
    }
}