package practice;

import java.util.Scanner;

public class TrucksAndContainers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int containers = 1;
        int truck = 1;
        //получение количество коробок от пользователя
        int boxes = scanner.nextInt();
        if (boxes > 0){
            System.out.println("Грузовик: " + truck);
            System.out.println("\tКонтейнер: " + containers);
        } else if (boxes == 0) {
            truck = 0;
            containers = 0;
        }
        for (int i = 1; i <= boxes; i++) {
            if (boxes == 0){
                break;
            }
            System.out.println("\t\tЯщик: " + i);
            if (i % 324 == 0 && boxes > i){
                ++truck;
                System.out.println("Грузовик: " + truck);
            }
            if (i % 27 == 0 && boxes > i){
                ++containers;
                System.out.println("\tКонтейнер: " + containers);
            }
        }
        System.out.println("Необходимо:\n" +
                "грузовиков - " + truck + " шт.\n" +
                "контейнеров - " + containers + " шт.");

        // TODO: вывести в консоль коробки разложенные по грузовикам и контейнерам
        // пример вывода при вводе 2
        // для отступа используйте табуляцию - \t

        /*
        Грузовик: 1
            Контейнер: 1
                Ящик: 1
                Ящик: 2
        Необходимо:
        грузовиков - 1 шт.
        контейнеров - 1 шт.
        */
    }

}
