import java.util.Arrays;

public final class InsertionSort {
    public static void sort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int value = a[i];
            int j = i;
            while (j > 0 && a[j - 1] > value) {
                a[j] = a[j - 1];
                j--;
            }
            a[j] = value;
        }
    }

    public static void main(String[] args) {
        int[] values = {5, -2, 4, 4, 0};
        sort(values);
        System.out.println(Arrays.toString(values));
    }
}
