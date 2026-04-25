public class Task1File1 {

    public static int Task1Stones(int[] stones) {
        int n = stones.length;

        buildMaxHeap(stones, n);

        while (n > 1) {

            int y = stones[0];
            stones[0] = stones[n - 1];
            n--;
            Sorts.MaxHeapHeapify(stones, n, 0);

            int x = stones[0];

            stones[0] = stones[n - 1];
            n--;
            Sorts.MaxHeapHeapify(stones, n, 0);

            if (y != x) {
                stones[n] = y - x;
                n++;

                siftUpMax(stones, n - 1);
            }
        }

        return n == 1 ? stones[0] : 0;
    }

    public static void buildMaxHeap(int[] arr, int n) {
        for (int i = n / 2 - 1; i >= 0; i--) {
            Sorts.MaxHeapHeapify(arr, n, i);
        }
    }

    public static void siftUpMax(int[] arr, int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;

            if (arr[parent] < arr[i]) {
                int temp = arr[parent];
                arr[parent] = arr[i];
                arr[i] = temp;
                i = parent;
            } else break;
        }
    }
}
