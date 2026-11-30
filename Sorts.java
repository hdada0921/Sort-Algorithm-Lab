import java.util.Arrays;

// Source: algorithms adapted from CS201 Lecture 13 (github.com/CS201Java/Lecture13)
public class Sorts {

    private static SortStats current = new SortStats();

    // PRE: a sort has been run. POST: returns stats of the most recent sort.
    public static SortStats getLastStats() {
        return current;
    }

    // PRE: arr not null. POST: arr sorted ascending, stats recorded.
    public static void selectionSort(int[] arr) {
        current = new SortStats();
        long start = System.nanoTime();
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            current.loops++;
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                current.loops++;
                current.comparisons++;
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            swap(arr, i, minIdx);
        }
        current.timeNano = System.nanoTime() - start;
    }

    // PRE: arr not null. POST: arr sorted ascending, stats recorded.
    public static void insertionSort(int[] arr) {
        current = new SortStats();
        long start = System.nanoTime();

        for (int i = 1; i < arr.length; i++) {
            current.loops++;
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                current.loops++;
                current.comparisons++;
                current.swaps++;
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        current.timeNano = System.nanoTime() - start;
    }

    // PRE: arr not null. POST: arr sorted ascending, stats recorded.
    public static void bubbleSort(int[] arr) {
        current = new SortStats();
        long start = System.nanoTime();
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            current.loops++;
            for (int j = 0; j < n - i - 1; j++) {
                current.loops++;
                current.comparisons++;
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j, j + 1);
                }
            }
        }
        current.timeNano = System.nanoTime() - start;
    }

    // PRE: arr not null. POST: arr sorted ascending, stats recorded.
    public static void mergeSort(int[] arr) {
        current = new SortStats();
        long start = System.nanoTime();
        mergeSortHelper(arr);
        current.timeNano = System.nanoTime() - start;
    }

    // PRE: arr not null. POST: arr sorted ascending.
    private static void mergeSortHelper(int[] arr) {
        current.comparisons++;
        if (arr.length < 2) {
            return;
        }
        int mid = arr.length / 2;
        int[] left = Arrays.copyOfRange(arr, 0, mid);
        int[] right = Arrays.copyOfRange(arr, mid, arr.length);

        mergeSortHelper(left);
        mergeSortHelper(right);
        merge(arr, left, right);
    }

    // PRE: left and right are sorted, sizes add up to arr.length. POST: arr holds both, sorted.
    private static void merge(int[] arr, int[] left, int[] right) {
        int i = 0, j = 0, k = 0;
        current.comparisons += 2;
        while (i < left.length && j < right.length) {
            current.loops++;
            current.comparisons++;
            if (left[i] <= right[j]) {
                arr[k++] = left[i++];
            } else {
                arr[k++] = right[j++];
            }
        }
        while (i < left.length) {
            current.loops++;
            arr[k++] = left[i++];
        }
        while (j < right.length) {
            current.loops++;
            arr[k++] = right[j++];
        }
    }

    // PRE: arr not null. POST: arr sorted ascending, stats recorded.
    public static void quickSort(int[] arr) {
        current = new SortStats();
        long start = System.nanoTime();
        quickSortHelper(arr, 0, arr.length - 1);
        current.timeNano = System.nanoTime() - start;
    }

    // PRE: low and high are valid bounds of arr. POST: arr[low..high] sorted.
    private static void quickSortHelper(int[] arr, int low, int high) {
        current.comparisons++;
        if (low < high) {
            int p = partition(arr, low, high);
            quickSortHelper(arr, low, p - 1);
            quickSortHelper(arr, p + 1, high);
        }
    }

    // PRE: low < high. POST: pivot (arr[high]) placed in final spot, index returned.
    private static int partition(int[] arr, int low, int high) {
        current.loops++;
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            current.loops++;
            current.comparisons++;
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    // PRE: i and j are valid indexes. POST: values swapped, swap counted.
    private static void swap(int[] arr, int i, int j) {
        int tmp = arr[i];
        arr[i] = arr[j];
        arr[j] = tmp;
        current.swaps++;
    }
}