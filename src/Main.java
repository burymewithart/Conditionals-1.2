//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1");
        int clientOS = 0;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        System.out.println("Задача 2");
        int clientOS2 = 1;
        int clientDeviceYear = 2014;
        boolean isOldDevice = clientDeviceYear < 2015;
        boolean iOS = clientOS2 == 0;
        boolean android = clientOS2 == 1;

        if (isOldDevice && iOS) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (isOldDevice && android) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (iOS) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (android) {
            System.out.println("Установите версию приложения для Android по ссылке");
        } else {
            System.out.println("Приложение недоступно для Вашей ОС");
        }
        System.out.println("Задача 3");
        int year = 2028;
        if (year < 1584) {
            System.out.println(year + " год: високосные годы были введены только с 1584 года");
        } else if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високосным");
        }
        System.out.println("Задача 4");
        int deliveryDistance = 80;
        if (deliveryDistance >= 100) {
            System.out.println("Свыше 100 км доставка отсутствует");
        } else if (deliveryDistance < 20) {
            System.out.println("Доставка будет осуществлена в течение суток");
        } else if (deliveryDistance <= 60) {
            System.out.println("Доставка будет осуществлена в течение 2-ух суток");
        } else {
            System.out.println("Доставка будет осуществлена в течение 3-ех суток");
        }
        System.out.println("Задача 5");
        int monthNumber = 13;
        if (monthNumber < 1 || monthNumber > 12) {
            System.out.println("Такого месяца нет!");
        } else {
            switch (monthNumber) {
                case 1:
                    System.out.println("Январь. Зима.");
                    break;
                case 2:
                    System.out.println("Февраль. Зима.");
                    break;
                case 3:
                    System.out.println("Март. Весна.");
                    break;
                case 4:
                    System.out.println("Апрель. Весна");
                    break;
                case 5:
                    System.out.println("Май. Весна.");
                    break;
                case 6:
                    System.out.println("Июнь. Лето.");
                    break;
                case 7:
                    System.out.println("Июль. Лето.");
                    break;
                case 8:
                    System.out.println("Август. Лето.");
                    break;
                case 9:
                    System.out.println("Сентябрь. Осень.");
                    break;
                case 10:
                    System.out.println("Октябрь. Осень.");
                    break;
                case 11:
                    System.out.println("Ноябрь. Осень.");
                    break;
                case 12:
                    System.out.println("Декабрь. Зима.");
                    break;
            }
        }
    }
}