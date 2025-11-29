import java.util.Scanner;

public class Ex1 {
    public static void run(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите элементы массива через пробел:");


        String inputLine = scanner.nextLine();
        String[] elements = inputLine.split("\\s+");

        int[] array = new int[elements.length];


        for (int i = 0; i < elements.length; i++) {
            while (true) {
                try {

                    if (elements[i].isEmpty()) {
                        continue;
                    }
                    array[i] = Integer.parseInt(elements[i]);
                    break;
                } catch (Exception e) {
                    System.out.print("Некорректный ввод элемента '" + elements[i] + "'. Введите целое число для замены: ");


                    while (true) {
                        try {
                            array[i] = scanner.nextInt();
                            break;
                        } catch (Exception er) {
                            System.out.print("Некорректный ввод. Введите целое число: ");
                            scanner.next();
                        }
                    }
                    break;
                }
            }
        }


        int firstchet = 0;
        boolean foundchet = false;

        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                firstchet = array[i];
                foundchet = true;
                break;
            }
        }


        if (foundchet) {
            for (int i = 0; i < array.length; i++) {
                if (array[i] % 2 == 0) {
                    array[i] += firstchet;
                }
            }
            System.out.println("Первое четное число: " + firstchet);
        } else {
            System.out.println("Четные числа в массиве отсутствуют");
        }

        System.out.print("Результирующий массив: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        scanner.close();
    }
}
