public class Exercise {
    public static void main(String[] args) {
        int[] elem = { 4, 9, 2, 7, 5 };
        int largest = elem[0];

        for (int i = 1; i < elem.length; i++) {
            if (elem[i] > largest) {
                largest = elem[i];
            }
        }
        System.out.println(largest);
    }
}
