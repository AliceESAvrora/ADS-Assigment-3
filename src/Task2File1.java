public class Task2File1 {

    public static int[] Task2KthLargest(int k, int[] nums, int[] adds) {

        int[] heap = new int[k];
        int size = 0;

        for (int num : nums) {

            if (size < k) {
                heap[size++] = num;

                if (size == k) {
                    buildMinHeap(heap, k);
                }
            } else {
                if (num > heap[0]) {
                    heap[0] = num;
                    Sorts.MinHeapHeapify(heap, k, 0);
                }
            }
        }

        int[] result = new int[adds.length];

        for (int i = 0; i < adds.length; i++) {

            int val = adds[i];

            if (size < k) {
                heap[size++] = val;

                if (size == k) {
                    buildMinHeap(heap, k);
                }
            } else {
                if (val > heap[0]) {
                    heap[0] = val;
                    Sorts.MinHeapHeapify(heap, k, 0);
                }
            }

            result[i] = heap[0];
        }

        return result;
    }

    public static void buildMinHeap(int[] arr, int n) {
        for (int i = n / 2 - 1; i >= 0; i--) {
            Sorts.MinHeapHeapify(arr, n, i);
        }
    }
}
