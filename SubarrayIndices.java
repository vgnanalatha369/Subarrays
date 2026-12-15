
public class SubarrayIndices {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3};

        for (int i = 0; i < arr.length; i++) {

            for (int j = i; j < arr.length; j++) {

                System.out.print("Start: " + i);
                System.out.print(", End: " + j);
                System.out.print(", Subarray: ");

                for (int k = i; k <= j; k++) {

                    System.out.print(arr[k] + " ");
                }

                System.out.println();
            }
        }
    }
}
