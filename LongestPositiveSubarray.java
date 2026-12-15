public class LongestPositiveSubarray {
    public static void main(String[] args) {

        int[] arr = {1, 2, 3, -1, 4, 5, 6, 7, -2};

        int count = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 0) {

                count++;

                if (count > maxLength) {
                    maxLength = count;
                }

            } else {

                count = 0;
            }
        }

        System.out.println("Longest Positive Subarray Length: " + maxLength);
    }
}