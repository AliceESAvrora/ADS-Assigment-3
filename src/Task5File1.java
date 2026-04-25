public class Task5File1 {

    public static int findKthLargest(int[] nums, int k) {
        return quickSelect(nums, 0, nums.length - 1,
                nums.length - k);
    }

    public static int quickSelect(int[] arr, int l, int r, int k) {

        int pivot = partition(arr, l, r);

        if (pivot == k) return arr[pivot];
        else if (pivot < k)
            return quickSelect(arr, pivot + 1, r, k);
        else
            return quickSelect(arr, l, pivot - 1, k);
    }

    public static int partition(int[] arr, int l, int r) {

        int pivot = arr[r];
        int i = l;

        for (int j = l; j < r; j++) {
            if (arr[j] <= pivot) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
            }
        }

        int temp = arr[i];
        arr[i] = arr[r];
        arr[r] = temp;

        return i;
    }
}