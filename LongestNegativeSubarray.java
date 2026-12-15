public class LongestNegativeSubarray {
    public static void main(String[] args) {

        int[] arr = {-1, -2, 3, -4, -5, -6, 2, -7};

        int count = 0;
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < 0) {

                count++;

                if (count > maxLength) {
                    maxLength = count;
                }

            } else {

                count = 0;
            }
        }

        System.out.println("Longest Negative Subarray Length: " + maxLength);
    }
}