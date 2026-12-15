
public class MinimumSubarraySum {

    public static void main(String[] args) {

        int[] arr = {1, -2, 3, 4, -1};

        int minSum = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {

                int sum = 0;

                for (int k = i; k <= j; k++) {

                    sum += arr[k];
                }

                minSum = Math.min(minSum, sum);
            }
        }

        System.out.println("Minimum Subarray Sum: " + minSum);
    }
}
