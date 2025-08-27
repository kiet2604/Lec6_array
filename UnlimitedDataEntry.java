package Lec6_Array;

import java.util.Scanner;
import java.util.ArrayList;

public class UnlimitedDataEntry {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        int input;

        System.out.println("Enter integers (enter -1 to stop):");

        while (true) {
            input = scanner.nextInt();
            if (input == -1) {
                break;
            }
            numbers.add(input);
        }

        System.out.println("Numbers entered: " + numbers);
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("The sum is: " + sum);

        scanner.close();
    }
}
