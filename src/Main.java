//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задача 1" + "\n");
        int clientOS = 1;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке" + "\n");
        } else if (clientOS == 1)
            System.out.println("Установите версию приложения для Android по ссылке" + "\n");
        else {
            System.out.println("Нет ответа" + "\n");
        }

        System.out.println("Задача 2" + "\n");
        int clientOS1 = 1;
        int clientDeviceYear = 2014;
        if (clientOS1 == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке" + "\n");
        } else if (clientOS1 == 1 && clientDeviceYear >= 2015) {
            System.out.println("Установите обычную версию приложения для iOS по ссылке" + "\n");
        } else if (clientOS1 == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке" + "\n");
        } else if (clientOS1 == 0 && clientDeviceYear >= 2015) {
            System.out.println("Установите обычную версию приложения для Android по ссылке" + "\n");
        } else {
            System.out.println("Нет ответа" + "\n");
        }

        System.out.println("Задача 3" + "\n");
        int year = 2021;
        if (year < 1584) {
            System.out.println("Год должен быть больше 1584" + "\n");
            return;
        }
        if ((year % 400 == 0) || ((year % 4 == 0) && (year % 100 != 0))) {
            System.out.println(year + " год является високосным" + "\n");
        } else {
            System.out.println(year + " год не является високосным" + "\n");
        }

        System.out.println("Задача 4" + "\n");
        int deliveryDistance = 12;
        int deliveryDays = 0;
        if (deliveryDistance < 0) {
            System.out.println("Некорректное значение, введите значение больше 0" + "\n");
            return;
        }
        if (deliveryDistance > 100) {
            System.out.println("Доставки нет" + "\n");
            return;
        }
        if (deliveryDistance >= 0 && deliveryDistance <= 20) {
            deliveryDays += 1;
        }
        if (deliveryDistance > 20 && deliveryDistance <= 60) {
            deliveryDays += 2;
        } else if (deliveryDistance > 60 && deliveryDistance <= 100) {
            deliveryDays += 3;
        }
        System.out.println("Потребуется дней: " + deliveryDays + "\n");

        System.out.println("Задача 5" + "\n");
        int monthNumber = 13;
        if (monthNumber < 1 | monthNumber > 12) {
            System.out.println("Номер месяца должен быть от 1 до 12" + "\n");
            return;
        }
        String season;
        switch (monthNumber) {
            case 12:
            case 1:
            case 2:
                season = "зима";
                break;
            case 3:
            case 4:
            case 5:
                season = "весна";
                break;
            case 6:
            case 7:
            case 8:
                season = "лето";
                break;
            case 9:
            case 10:
            case 11:
                season = "осень";
                break;
            default:
                season = "неизвестный сезон";
                break;
        }
        String monthName;
        switch (monthNumber) {
            case 12:
                monthName = "декабрь";
                break;
            case 1:
                monthName = "январь";
                break;
            case 2:
                monthName = "февраль";
                break;
            case 3:
                monthName = "март";
                break;
            case 4:
                monthName = "апрель";
                break;
            case 5:
                monthName = "май";
                break;
            case 6:
                monthName = "июнь";
                break;
            case 7:
                monthName = "июль";
                break;
            case 8:
                monthName = "август";
                break;
            case 9:
                monthName = "август";
                break;
            case 10:
                monthName = "сентябрь";
                break;
            case 11:
                monthName = "ноябрь";
                break;
            default:
                monthName = "не существует";
                break;
        }
        System.out.println(monthNumber + "-й месяц (он же " + monthName + ") принадлежит к сезону " + season);
    }
}