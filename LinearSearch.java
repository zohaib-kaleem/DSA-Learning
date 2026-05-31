public class LinearSearch {
    public static int linearSearch(int arr[], int key) {
        int index = 0;
        for (int i : arr)
            if (i == key)
                return index;
            else
                index++;

        return -1;
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };

        System.out.println(linearSearch(arr, 4));
    }
}
