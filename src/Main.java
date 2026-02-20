import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

    private static void printEvenNumbers(List<Integer> numbers) {
        List<Integer> evens = EvenNumberFilter.filterEvenNumbers(numbers);
        System.out.println("Original List: " + numbers);
        System.out.println("Even Numbers List: " + evens);
        System.out.println();
    }

    public static void main(String[] args) {
        printEvenNumbers(Collections.emptyList());
        printEvenNumbers(Arrays.asList(1, 2, 3, 4, 5 ,6 ,7 ,8 ,9 ,10));
    }
}