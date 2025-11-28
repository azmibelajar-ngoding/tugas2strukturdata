import java.util.Arrays;

public class soal2 {

    static void countSortDescending(int[] arr) {
        int n = arr.length;

        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        int[] count = new int[max + 1];

        for (int i = 0; i < n; i++) {
            count[arr[i]]++;
        }

        int index = 0;
        for (int i = max; i >= 0; i--) {
            while (count[i] > 0) {
                arr[index] = i; 
                index++;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {
        int[] data = {5, 12, 5, 1, 8, 20, 3, 12, 1, 9};

        System.out.println("Data Awal:");
        System.out.println(Arrays.toString(data));

        countSortDescending(data);

        System.out.println("\nData Setelah Diurutkan (Descending):");
        System.out.println(Arrays.toString(data));
    }
}