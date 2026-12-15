

public class MaximumCircularSubarraySum {

    public static int maxSubarraySumCircular(int[] arr) {

        int totalSum = 0;

        int currentMax = 0;
        
        int maxSum = Integer.MIN_VALUE;

        int currentMin = 0;
        int minSum = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            totalSum += arr[i];

            currentMax = Math.max(arr[i], currentMax + arr[i]);
            maxSum = Math.max(maxSum, currentMax);

            currentMin = Math.min(arr[i], currentMin + arr[i]);
            minSum = Math.min(minSum, currentMin);
        }

        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
    }

    public static void main(String[] args) {

        int[] arr = {5, -3, 5};

        System.out.println(maxSubarraySumCircular(arr));
    }
}
