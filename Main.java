import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random r = new Random();
        Scanner scanner = new Scanner(System.in);
        int len = r.nextInt(3,30);
        int[] arr = new int[len];

        for (int i = 0; i < len; i++){
            System.out.print(i + " ");
        }
        System.out.println();
        for (int i = 0; i < len; i++){
            arr[i] = r.nextInt(100);
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println("Введите значение, которое хотите найти в массиве: ");
        int number = scanner.nextInt();
        LineFinder(arr, number);

        int[] arrSorted = sort(arr);
        BinarFinder(arrSorted, number);

    }
    public static void BinarFinder(int[] arr, int number){
        int numberOfStep = 0;
        int mind = arr.length/2;
        boolean isFinded = false;

        while (!isFinded){
            numberOfStep++;
            if (arr[mind] > number){
                mind = mind/2;
            } else if (arr[mind] == number) {
                isFinded = true;
            } else{
                mind = mind + mind/2;
            }
        }
        numberOfStep++;
        System.out.println("Количество шагов поиска при бинарном поиске: " + numberOfStep);
    }
    public static void LineFinder(int[] arr, int number){
        int numberOfStep = 100000;
        for (int i = 0; i < arr.length; i++){
            if (arr[i] == number && number != 100000){
                numberOfStep = i;
            }
        }
        numberOfStep++;
        System.out.println("Количество шагов поиска при линейном поиске: " + numberOfStep);
    }
    public static int[] sort(int[] arr){
        for (int i = 0; i < arr.length; i++){
            for (int j = i; j < arr.length; j++){
                if (arr[i] > arr[j]){
                    int b = arr[i];
                    arr[i] = arr[j];
                    arr[j] = b;
                }
            }
        }
        return arr;
    }
}