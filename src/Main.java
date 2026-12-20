public class Main {
    //метод для задачи 1
    public static void checkYear(int year) {
        if ((year % 4 == 0 && year % 100 != 0) || (year % 4 == 0 && year % 400 == 0)) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год является невисокосным");
        }
    }

    //метод для задачи 2
    public static void checkApp(int yearPhone, int OS) {
        if (yearPhone >= 2015 && OS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (yearPhone < 2015 && OS == 0) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (yearPhone < 2015 && OS == 1) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (yearPhone >= 2015 && OS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Ошибка");
        }
    }

    //метод для задачи 3
    public static void deliveryDays(int deliveryDistance, int days) {
        if (deliveryDistance < 20) {
            days = 1;
            System.out.println("Потребуется дней - " + days);
        } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
            days += 2;
            System.out.println("Потребуется дней - " + days);
        } else if (deliveryDistance >= 60 && deliveryDistance < 100) {
            days += 3;
            System.out.println("Потребуется дней - " + days);
        } else {
            System.out.println("Доставки нет");
        }
    }


    public static void main(String[] args) {

        System.out.println("Задача 1.");
        int year = 2021;
        checkYear(year);

        System.out.println("Задача 2.");
        int yearPhone = 2015;
        int OS = 0;
        checkApp(yearPhone, OS);

        System.out.println("Задача 3.");
        int deliveryDistance = 95;
        int days = 0;
        deliveryDays(deliveryDistance, days);
    }
}