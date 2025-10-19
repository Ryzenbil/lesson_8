package practice;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Birthdays {

    public static void main(String[] args) {

        int day = 31;
        int month = 12;
        int year = 1990;
        System.out.println();
        String text1 =  "";

    }

    public static String collectBirthdays(int year, int month, int day) {

        //TODO реализуйте метод для построения строки в следующем виде
        //0 - 31.12.1990 - Mon
        //1 - 31.12.1991 - Tue
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        LocalDate birthday = LocalDate.of(year, month, day);
        LocalDate today = LocalDate.now();
        String text = "";

        for (int i = 0; ; i++) {
            if (birthday.isAfter(today)) {
                break;
            }
            text = text + (i + " - " + formatter.format(birthday) + " - " +
                    birthday.getDayOfWeek().toString().substring(0, 1).toUpperCase() +
                    birthday.getDayOfWeek().toString().substring(1, 3).toLowerCase()) + "\n";
            birthday = birthday.plusYears(1);
        }
        return text;
    }
}
