package Lec6_Array;
public class FindtheSecondLargestElement {
    public static int FindtheSecondLargestElement(int[] array) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : array) {
            if (num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;
            }
        }

        return secondLargest;
    }

    public static void main(String[] args) {
        int[] numbers = {10, 5, 8, 20, 15, 20};

        int secondLargest = FindtheSecondLargestElement(numbers);
        System.out.println("The second-largest element is: " + secondLargest);
    }
}

