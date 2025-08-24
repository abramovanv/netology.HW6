import java.util.Random;
import java.util.Scanner;


public class Main {
    public static final int SIZE = 8;

    public static void printArray(int[][] a) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.format("%4d", a[i][j]);
            }
            System.out.println();
        }
        System.out.println();
    }

    public static int[][] moveArray(int[][] b, int degree) {
        int len = b.length;
        int result[][] = new int[len][len];
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {

                if (degree == 90) {
                    result[i][j] = b[len - 1 - j][i];
                }
                if (degree == 180) {
                    result[i][j] = b[len - 1 - i][len - 1 - j];
                }
                if (degree == 270) {
                    result[len - 1 - j][i] = b[i][j];
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int colors[][] = new int[SIZE][SIZE];
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Введите угол поворота массива." + "\n" + "Допустимые значения - 90, 180, 270." + "\n" + "Для выхода - end");
            String input = scanner.nextLine();
            if ("end".equals(input)) {
                break;
            }
            int degree = Integer.parseInt(input);
            if (degree == 90 || degree == 180 || degree == 270) {
                for (int i = 0; i < SIZE; i++) {
                    for (int j = 0; j < SIZE; j++) {
                        colors[i][j] = random.nextInt(256);
                    }
                }
                printArray(colors);
                System.out.println("Массив после поворота на " + degree + " градусов." + "\n");
                printArray(moveArray(colors, degree));

            } else {
                System.out.println("Введено недопустимое значение угла поворота");
            }

        }
    }
}