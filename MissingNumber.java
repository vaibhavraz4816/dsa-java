import java.util.*;

public class MissingNumber {
    private static int findMissing(int[] arr) {
        int n = arr.length;
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : arr) {
            map.put(num, 1);
        }

        for (int i = 0; i < n; i++) {
            if (!map.containsKey(i)) {
                return i;

            }

        }
        return -1;

    }

    public static void main(String[] args) {
        int arr[] = {4, 0, 1, 3, 5};
        int result = findMissing(arr);
        System.out.println("Result is "+result);

    }
}
