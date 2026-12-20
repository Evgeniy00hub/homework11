import java.util.*;
public class Main {

    //метод для задачи 1
    public static void checkYear(int year) {
        if (isCurrentYear(year)) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год является невисокосным");
        }
    }

    private static boolean isCurrentYear(int year) {
        return ((year % 4 == 0 && year % 100 != 0) || (year % 4 == 0 && year % 400 == 0));
    }
}
    public static void main(String[] args) {
        System.out.println("Задача 1.");
        int year = 2021;
        Main.checkYear(year);

            System.out.println("Задача 2.");
        //Напишите метод, куда подаются два параметра: тип операционной системы (0 — iOS, 1 — Android )
        // и год выпуска устройства. Если устройство старше текущего года, предложите ему установить
        // облегченную версию. Текущий год можно получить таким способом:
        //int currentYear = LocalDate.now().getYear();
        //Или самим задать значение вручную — ввести в переменную числовое значение.
        //В результате программа должна выводить в консоль сообщение, какую версию приложения
        // (обычную или облегченную) и для какой ОС (Android или iOS) установить пользователю.
        public static void appPhone(int yearProduct) {
            System.out.println("Установите");
        }
            int yearPhone = 2015;
            int OS = 0;
            if (yearPhone >= 2015 && OS == 0) {
                System.out.println("Установите версию приложения для iOS по ссылке");
            } else if (yearPhone < 2015 && OS == 0) {
                System.out.println("Установите облегченную версию приложения для iOS по ссылке");
            } else if (yearPhone >= 2015 && OS == 1) {
                System.out.println("Установите версию приложения для Android по ссылке");
            } else if (yearPhone < 2015 && OS == 1) {
                System.out.println("Установите облегченную версию приложения для Android по ссылке");
            } else {
                System.out.println("Ошибка");
            }
        }
}