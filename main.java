import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MyDiary {

    static Scanner scanner = new Scanner(System.in);

    static LocalDate[] dates = new LocalDate[50];
    static String[] notes = new String[50];

    public static void main(String[] args) {

        int choice = 0;

        while (choice != 4) {

            menu();

            try {

                choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        addNote();
                        break;

                    case 2:
                        deleteNote();
                        break;

                    case 3:
                        showNotes();
                        break;

                    case 4:
                        System.out.println("До побачення!");
                        break;

                    default:
                        System.out.println("Невірний вибір.");

                }

            } catch (Exception e) {
                System.out.println("Некоректне введення.");
            }

        }

    }

    public static void menu() {

        System.out.println();
        System.out.println("====== Мій щоденник ======");
        System.out.println("1 - Додати запис");
        System.out.println("2 - Видалити запис");
        System.out.println("3 - Переглянути записи");
        System.out.println("4 - Вихід");
        System.out.print("Ваш вибір: ");

    }

    public static void addNote() {

        int index = -1;

        for (int i = 0; i < dates.length; i++) {

            if (dates[i] == null) {
                index = i;
                break;
            }

        }

        if (index == -1) {

            System.out.println("Щоденник заповнений.");
            return;

        }

        try {

            System.out.print("Введіть дату (рррр-мм-дд): ");
            LocalDate date = LocalDate.parse(scanner.nextLine());

            System.out.println("Введіть текст запису.");
            System.out.println("Для завершення введіть: END");

            String text = "";
            String line;

            while (true) {

                line = scanner.nextLine();

                if (line.equals("END")) {
                    break;
                }

                text = text + line + "\n";
            }

            dates[index] = date;
            notes[index] = text;

            System.out.println("Запис успішно додано.");

        } catch (DateTimeParseException e) {

            System.out.println("Невірний формат дати.");

        }

    }

    public static void deleteNote() {

        try {

            System.out.print("Введіть дату (рррр-мм-дд): ");
            LocalDate date = LocalDate.parse(scanner.nextLine());

            boolean found = false;

            for (int i = 0; i < dates.length; i++) {

                if (dates[i] != null && dates[i].equals(date)) {

                    dates[i] = null;
                    notes[i] = null;

                    found = true;

                    System.out.println("Запис видалено.");

                    break;

                }

            }

            if (!found) {

                System.out.println("Запис не знайдено.");

            }

        } catch (DateTimeParseException e) {

            System.out.println("Невірний формат дати.");

        }

    }

    public static void showNotes() {

        boolean empty = true;

        for (int i = 0; i < dates.length; i++) {

            if (dates[i] != null) {

                empty = false;

                System.out.println("----------------------------");
                System.out.println("Дата: " + dates[i]);
                System.out.println(notes[i]);

            }

        }

        if (empty) {

            System.out.println("Записів немає.");

        }

    }

}
