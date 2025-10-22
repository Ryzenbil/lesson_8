package practice;

import com.puppycrawl.tools.checkstyle.checks.LineSeparatorOption;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

public class Birthdays {

    public static void main(String[] args) {

        int day = 31;
        int month = 12;
        int year = 1990;

        System.out.println(collectBirthdays(day, month, year));

    }

    public static String collectBirthdays(int year, int month, int day) {

        //TODO реализуйте метод для построения строки в следующем виде
        //0 - 31.12.1990 - Mon
        //1 - 31.12.1991 - Tue

        String result = "";
        LocalDate birthday = LocalDate.of(day, month, year);
        LocalDate today = LocalDate.now();
        String text = "";
        int i = 0;

        while (!birthday.isAfter(today)) {
            text = text + i + " - " + birthday.format(DateTimeFormatter.ofPattern("dd.MM.yyyy"))
                    + " - " + birthday.getDayOfWeek().getDisplayName(TextStyle.SHORT, Locale.US)
                    + System.lineSeparator();
            birthday = birthday.plusYears(1);
            i++;

        }
        return text;
    }
}



