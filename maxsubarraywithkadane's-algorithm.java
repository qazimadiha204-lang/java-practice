class kadansalgorithm {

    // Prefix Sum Method - O(n^2)
    public static void printSubarrays(int number[]) {
        if (number.length == 0) {
            System.out.println("Array is empty");
            return;
        }

        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[number.length];

        prefix[0] = number[0];
        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i - 1] + number[i];
        }

        for (int i = 0; i < number.length; i++) {
            int start = i;
            for (int j = i; j < number.length; j++) {
                int end = j;
                int currSum = (start == 0) ? prefix[end] : prefix[end] - prefix[start - 1];
                if (maxSum < currSum) {
                    maxSum = currSum;
                }
            }
        }
        System.out.println("Max sum by Prefix Sum = " + maxSum);
    }

    // Kadane's Algorithm - O(n)
    public static void kadanes(int numbers[]) {
        if (numbers.length == 0) {
            System.out.println("Array is empty");
            return;
        }

        int ms = Integer.MIN_VALUE;
        int cs = 0;

        for (int i = 0; i < numbers.length; i++) {
            cs = cs + numbers[i];
            ms = Math.max(cs, ms);
            if (cs < 0) {
                cs = 0;
            }
        }
        System.out.println("Max sum by Kadane's = " + ms);
    }

    public static void main(String args[]) {
        int number[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        printSubarrays(number);
        kadanes(number);
    }
}
