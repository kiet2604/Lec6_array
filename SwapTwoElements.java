package Lec6_Array;

public class SwapTwoElements {

    public static void swap(int[] array, int index1, int index2) {
        int temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};

        System.out.println("Original array:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        swap(numbers, 0, 2);

        System.out.println("\nArray after swapping:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
    }
}
