public class BinarySearch {
    public static int binarySearch(int arr[], int key) {
        int min = 0;
        int max = arr.length - 1;

        while (min <= max) {
            int index = min + (max - min) / 2;

            if (arr[index] == key) {
                return index;
            } else if (arr[index] < key) {
                min = index + 1;
            } else {
                max = index - 1;
            }
        }

        return -1; // Not found
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };

        System.out.println(binarySearch(arr, 4));
    }
}
