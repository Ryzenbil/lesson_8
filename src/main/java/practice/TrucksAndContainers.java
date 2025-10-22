package practice;

import java.util.Scanner;

public class TrucksAndContainers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        //получение количество коробок от пользователя
        int boxes = scanner.nextInt();
        int boxesPerContainer = 27;
        int containersPerTruck = 12;

        int containerCount = 0;
        int truckCount = 0;

        // TODO: вывести в консоль коробки разложенные по грузовикам и контейнерам
        // пример вывода при вводе 2
        // для отступа используйте табуляцию - \t

        for (int box = 1; box <= boxes; box++) {

            if ((box -1) % boxesPerContainer == 0) {
                containerCount++;

                if ((containerCount -1) % containersPerTruck == 0) {
                    truckCount++;
                    System.out.println( "Truck: " + truckCount);
                }

                System.out.println( "\tContainer: " + containerCount);
            }
            System.out.println("\t\tBox: " + box);
        }
        System.out.println("Needed: ");
        System.out.println("trucks - " + truckCount);
        System.out.println("containers - " + containerCount);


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
