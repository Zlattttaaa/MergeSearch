import java.util.Arrays;
import java.util.Random;

public class ArrayUtils {

    // Метод сортування злиттям
    public static void mergeSort(int[] array) {

        if (array == null || array.length < 2) {
            return;
        }

        int mid = array.length / 2;

        int[] left = new int[mid];
        int[] right = new int[array.length - mid];

        // Копіювання елементів
        for (int i = 0; i < mid; i++) {
            left[i] = array[i];
        }

        for (int i = mid; i < array.length; i++) {
            right[i - mid] = array[i];
        }

        // Рекурсія
        mergeSort(left);
        mergeSort(right);

        // Злиття
        merge(array, left, right);
    }

    // Метод злиття
    private static void merge(int[] array, int[] left, int[] right) {

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {

            if (left[i] <= right[j]) {
                array[k] = left[i];
                i++;
            } else {
                array[k] = right[j];
                j++;
            }

            k++;
        }

        // Копіюємо залишки
        while (i < left.length) {
            array[k] = left[i];
            i++;
            k++;
        }

        while (j < right.length) {
            array[k] = right[j];
            j++;
            k++;
        }
    }

    // Метод бінарного пошуку
    public static int binarySearch(int[] array, int target) {

        int left = 0;
        int right = array.length - 1;

        while (left <= right) {

            int mid = (left + right) / 2;

            if (array[mid] == target) {
                return mid;
            }

            if (array[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    // Головний метод
    public static void main(String[] args) {

        Random random = new Random();

        int[] array = new int[10];

        // Заповнення випадковими числами
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(100);
        }

        System.out.println("Початковий масив:");
        System.out.println(Arrays.toString(array));

        // Сортування
        mergeSort(array);

        System.out.println("Відсортований масив:");
        System.out.println(Arrays.toString(array));

        // Пошук
        int target = array[4];

        int result = binarySearch(array, target);

        if (result != -1) {
            System.out.println("Елемент " + target +
                    " знайдено за індексом: " + result);
        } else {
            System.out.println("Елемент не знайдено");
        }
    }
}