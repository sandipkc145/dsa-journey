public class SecondLargest {
    public static void secondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            System.out.println("No second largest element");
            return;
        }

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        boolean hasSecond = false;

        for (int num : arr) {
            if (num > max1) {
                if (max1 != Integer.MIN_VALUE || hasSecond) {
                    max2 = max1;
                    hasSecond = true;
                }
                max1 = num;
            } else if (num < max1 && (!hasSecond || num > max2)) {
                max2 = num;
                hasSecond = true;
            }
        }

        if (!hasSecond) {
            System.out.println("Max: " + max1 + ", no distinct second max");
        } else {
            System.out.println("Max: " + max1 + ", secondMax: " + max2);
        }
    }

    public static void main(String[] args) {
        secondLargest(new int[]{-9, -9, -5, -1}); // Max: -1, secondMax: -5
        secondLargest(new int[]{-1, -1, -5, -9}); // Max: -1, secondMax: -5
        secondLargest(new int[]{10, 5, 10});      // Max: 10, secondMax: 5
        secondLargest(new int[]{7, 7, 7});        // Max: 7, no distinct second max
    }
}