package Arrays.prefixsum;

public class equilibriumindex {

    public static void main(String[] args) {

        int[] arr = {-7, 1, 5, 2, -4, 3, 0};

        int totalSum = 0;
        for (int x : arr) totalSum += x;

        int leftSum = 0;

        for (int i = 0; i < arr.length; i++) {
            totalSum -= arr[i];   // now totalSum is rightSum

            if (leftSum == totalSum) {
                System.out.println("Equilibrium index: " + i);
                return;
            }

            leftSum += arr[i];
        }

        System.out.println("No equilibrium index");
    }
}

    

