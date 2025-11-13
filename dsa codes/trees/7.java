interface Sortable {
    void sort(int[] arr);
}

class BubbleSort implements Sortable {
    public void sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("Bubble Sorted Array: " + java.util.Arrays.toString(arr));
    }
}

class SelectionSort implements Sortable {
    public void sort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
        System.out.println("Selection Sorted Array: " + java.util.Arrays.toString(arr));
    }
}

public class Main7 {
    public static void main(String[] args) {
        int[] arr = {5, 2, 9, 1, 5, 6};
        Sortable b = new BubbleSort();
        Sortable s = new SelectionSort();
        b.sort(arr.clone());
        s.sort(arr.clone());
    }
}
