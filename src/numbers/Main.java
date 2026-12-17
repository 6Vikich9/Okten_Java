package numbers;

import java.util.Arrays;

public class Main
{
    public static void main(String[] args)
    {
        int[] numbers = {45, 3, 90, 17, 60, 8, 21, 100, 5, 33, 70, 12, 1, 99, 40, 27, 14, 30, 56, 9};

        int[] sorted = Arrays.stream(numbers).sorted().toArray();
        System.out.println("Sorted: " + Arrays.toString(sorted));

        int[] by3 = Arrays.stream(sorted).filter(n -> n % 3 == 0).toArray();
        System.out.println("Multiples of 3: " + Arrays.toString(by3));

        int[] by10 = Arrays.stream(sorted).filter(n -> n % 10 == 0).toArray();
        System.out.println("Multiples of 10: " + Arrays.toString(by10));

        Arrays.stream(sorted).forEach(n -> System.out.print(n + " "));
        System.out.println();

        int[] tripled = Arrays.stream(sorted).map(n -> n * 3).toArray();
        System.out.println("Multiplied by 3: " + Arrays.toString(tripled));
    }
}

