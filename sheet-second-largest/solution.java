public class Main {
    /**
     * nums: long[]
     *
     * Returns long: the second largest different value, or -1.
     */
    static long secondLargest(long[] nums) {
        long largest = -1;
        long second = -1;

        for (long num : nums) {
            if (num > largest) {
                second = largest;
                largest = num;
            } else if (num < largest && num > second) {
                second = num;
            }
        }

        return second;
    }

    public static void main(String[] args) {
        System.out.println(secondLargest(new long[]{4L, 9L, 9L, 6L})); // 6
        System.out.println(secondLargest(new long[]{5L, 5L, 5L}));     // -1
    }
}
