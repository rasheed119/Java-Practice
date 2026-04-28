public class Main {
    public static void main(String[] args) {
        int[] arr = {10, 20, 20,35,35, 4, 45};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > first) {
                second = first;   // update second
                first = num;      // update first
            } else if (num > second && num != first) {
                second = num;     // update second only
            }
        }

        if (second == Integer.MIN_VALUE) {
            System.out.println("No second largest element");
        } else {
            System.out.println("Second largest: " + second);
        }
    }
}