
public class SmallestLengthSubarray {

    public static void main(String[] args) {

        int[] arr = {2, 3, 1, 2, 4, 3};

        int target = 7;

        int minLength = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {

            int sum = 0;

            for (int j = i; j < arr.length; j++) {

                sum += arr[j];

                if (sum > target) {

                    int length = j - i + 1;

                    minLength = Math.min(minLength, length);

                    break;
                }
            }
        }

        if (minLength == Integer.MAX_VALUE) {

            System.out.println("No subarray found");

        } else {

            System.out.println("Minimum Length: " + minLength);
        }
    }
}
