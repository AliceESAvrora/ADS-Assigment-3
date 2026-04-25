public class Searches {

    public static void LinearSearch(int[] arr,int n) {
        int position = 0;
        for(int i=0; i < arr.length; i++){
            if (n == arr[i]) {
                position = i+1;
                System.out.print("Element " + n + " is found in position " + position);
                return;
            }
        }
        System.out.print("No element is found");
    }

    public static void BinarySearch(int[] arr, int n) {
        Sorts.QuickSort(arr);
        System.out.println("Sorted array: ");
        for(int i : arr ) {
            System.out.print(i + " ");
        }
        int left = 0;
        int right = arr.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (arr[mid] == n) {
                System.out.println("");
                System.out.println("Element " + n + " is found in position " + (mid+1));
                return;
            }
            else if (arr[mid] < n) {
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }

        System.out.println("No element is found");
    }
}

