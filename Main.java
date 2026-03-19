import java.util.Scanner;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static String file = "text4.txt";

    public static void main(String[] args) {

        while (true) {

            System.out.println("1 - Записати у файл");
            System.out.println("2 - Читати все");
            System.out.println("3 - Читати діапазон");
            System.out.println("4 - Вихід");

            try {
                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 1)
                    writeFile();
                else if (choice == 2)
                    readFile();
                else if (choice == 3)
                    readRange();
                else if (choice == 4)
                    break;
                else
                    throw new IllegalArgumentException("Немає такого пункту");

            } catch (NumberFormatException e) {
                System.out.println("Введіть число");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static void writeFile() {
        System.out.println("Пишіть - Вийти");//інструкція користувачу щоб перестати записувати

        try (BufferedWriter w = new BufferedWriter(new FileWriter(file, true))) {//відкриття файлу - дозапис в нього - закриття автоматично

            int num = countLines() + 1;//рахування кількості рядків

            while (true) {//цикл для введення рядків
                String text = sc.nextLine();

                if (text.equals("Вийти"))
                    break;//визід з циклу

                if (text.length() == 0) {
                    System.out.println("Порожній рядок");
                    continue;//пропускання порожнього рядка
                }

                w.write(text);//запис у файол
                w.newLine();//перехід на новий рядок файлу

                System.out.println(num + ": " + text);//вивід номеру рядка і текст
                num++;//збільшення номеру

            }
        } catch (IOException e) {
            System.out.println("Помилка запису у файл");//перевірка рядка
        }
    }

    static void readFile() {
        try (BufferedReader r = new BufferedReader(new FileReader(file))) {//відкриття читання файлу

            String line;//рядок файлц
            int num = 1;//номер рядка

            while ((line = r.readLine()) != null) {//читання файлу рядок за рядком
                System.out.println(num + ": " + line);//вивід номеру і таксту
                num++;//наступгий рядок
            }

            if (num == 1) {//якщо файл пустий
                System.out.println("Файл порожній");
            }

        } catch (IOException e) {
            System.out.println("Помилка читання файлу");
        }
    }

    static void readRange() {

        try {
            System.out.print("З: ");
            int a = Integer.parseInt(sc.nextLine());

            System.out.print("До: ");
            int b = Integer.parseInt(sc.nextLine());
//користувач вводить номер запису
            if (a > b) {//переаірка діапазону
                throw new IllegalArgumentException("Початок більше кінця");//помилка якщо діапазон більший
            }

            try (BufferedReader r = new BufferedReader(new FileReader(file))) {
                String line;
                int num = 1;

                while ((line = r.readLine()) != null) {

                    if (num >= a && num <= b) {//переаірка діапазону
                        System.out.println(num + ": " + line);//вивід потрібних рядків введенего діапазону
                    }
                    num++;
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Введіть числа");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("Помилка читання файлу");//пеервірка помилок
        }
    }

    static int countLines() {//рахунок кількості файлів
        int count = 0;//лічильник

        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            while (r.readLine() != null) {//рахування рядків
                count++;//додавання рядків
            }
        } catch (IOException e) {
            System.out.println("Помилка підрахунку рядків");
        }

        return count;//поверння змінної
    }
}