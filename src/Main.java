public class Main {

    public static void main(String[] args) {
        /*
        int[] arr = {4, 10, 3, 5, 1, 7, 0, 6, 12 ,-7, -1,-11 ,76};
        System.out.println("Raw array: ");
        for(int i : arr ) {
            System.out.print(i + " ");
        }
        System.out.println();
        Sorts.QuickSort(arr);
        System.out.println("Sorted array: ");
        for(int i : arr ) {
            System.out.print(i + " ");
        }
        */



        System.out.println("\n\nFile3.2 : Task 1:\nInitial stones: ");
        int[] stones = {2,7,4,1,8,1};
        for(int i : stones ) {
            System.out.print(i + " ");
        }
        System.out.println("\nStones: ");
        System.out.println(Task1File1.Task1Stones(stones));



        System.out.println("\n\nFile3.2 : Task 2:\nInitial nums and adds: ");
        int k = 3;
        int[] nums = {4, 5, 8, 2};
        int[] adds = {3, 5, 10, 9, 4};
        for(int i : nums ) {
            System.out.print(i + " ");
        }
        System.out.println();
        for(int i : adds ) {
            System.out.print(i + " ");
        }
        System.out.println("\nResult: ");
        int[] res = Task2File1.Task2KthLargest(k, nums, adds);
        for (int x : res) {
            System.out.print(x + " ");
        }
        System.out.println();



        System.out.println("\n\nFile3.2 : Task 3: Twitter\n");
        System.out.println("Posting tweets:");
        Task3File1.postTweet(1, 5);
        Task3File1.postTweet(1, 3);
        Task3File1.postTweet(1, 2);
        Task3File1.postTweet(2, 6);
        System.out.println("Follow operations:");
        Task3File1.follow(1, 2);
        Task3File1.follow(2, 1);
        System.out.println("News feed for user 1:");
        System.out.println(Task3File1.getNewsFeed(1));
        System.out.println("Unfollow 1 -> 2");
        Task3File1.unfollow(1, 2);
        System.out.println("News feed for user 1:");
        System.out.println(Task3File1.getNewsFeed(1));



        System.out.println("\n\nFile3.2 : Task 4: Task Scheduler\n");
        char[] tasks = {'A','A','A','A','B','B','B','B'};
        int n = 2;
        System.out.print("Tasks: ");
        for(char c : tasks) {
            System.out.print(c + " ");
        }
        System.out.println("Cooldown n = " + n);
        System.out.println("Minimum time: ");
        System.out.println(Task4File1.taskScheduler(tasks, n));



        System.out.println("\n\nFile3.2 : Task 5: Kth Largest Element\n");
        int[] nums5 = {3,2,1,5,6,4};
        int k5 = 2;
        System.out.print("Array: ");
        for(int i : nums5) {
            System.out.print(i + " ");
        }
        System.out.println("k = " + k5);
        System.out.println("Result: ");
        System.out.println(Task5File1.findKthLargest(nums5, k5));



        System.out.println("\n\nFile3.2 : Task 6: K Closest Points\n");
        int[][] points = {{3,3},{5,-1},{-2,4}};
        int k6 = 2;
        System.out.println("Points:");
        for(int[] p : points) {
            System.out.print("[" + p[0] + "," + p[1] + "] ");
        }
        System.out.println("k = " + k6);
        int[][] res6 = Task6File1.kClosest(points, k6);
        System.out.println("Result:");
        for(int[] p : res6) {
            System.out.println("[" + p[0] + "," + p[1] + "] ");
        }



        System.out.println("\n\nFile3.2 : Task 7: Median Finder\n");
        Task7File1.addNum(1);
        Task7File1.addNum(2);
        System.out.println("After [1,2]: ");
        System.out.println(Task7File1.findMedian());
        Task7File1.addNum(3);
        Task7File1.addNum(4);
        Task7File1.addNum(5);
        System.out.println("After [1,2,3,4,5]: ");
        System.out.println(Task7File1.findMedian());


        System.out.println("\n\nFile3.3 : Task 1: Palindrome");
        String s = "A man, a plan, a canal: Panama";
        System.out.println("Input: " + s);
        System.out.println("Result: " + Task1File2.isPalindrome(s));


        System.out.println("\n\nFile3.3 : Task 2: Two Sum");
        int[] nums2 = {2,7,11,15};
        int target = 9;
        System.out.print("Array: ");
        for(int i : nums2) System.out.print(i + " ");
        System.out.println("\nTarget: " + target);
        int[] res2 = Task2File2.twoSum(nums2, target);
        System.out.println("Result: " + res2[0] + " " + res2[1]);


        System.out.println("\n\nFile3.3 : Task 3: 3Sum");
        int[] nums3 = {-1,0,1,2,-1,-4};
        System.out.print("Array: ");
        for(int i : nums3) System.out.print(i + " ");
        System.out.println("\nResult:");
        System.out.println(Task3File2.threeSum(nums3));


        System.out.println("\n\nFile3.3 : Task 4: Container");
        int[] height = {1,8,6,2,5,4,8,3,7};
        System.out.print("Heights: ");
        for(int i : height) System.out.print(i + " ");
        System.out.println("\nMax area: " + Task4File2.maxArea(height));


        System.out.println("\n\nFile3.3 : Task 5: Rain Water");
        int[] rain = {0,1,0,2,1,0,1,3,2,1,2,1};
        System.out.print("Landscape: ");
        for(int i : rain) System.out.print(i + " ");
        System.out.println("\nWater: " + Task5File2.trap(rain));

    }
}