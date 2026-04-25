import java.util.*;

public class Task7File1 {

    static PriorityQueue<Integer> left =
            new PriorityQueue<>(Collections.reverseOrder());

    static PriorityQueue<Integer> right =
            new PriorityQueue<>();

    public static void addNum(int num) {

        left.add(num);

        right.add(left.poll());

        if (right.size() > left.size()) {
            left.add(right.poll());
        }
    }

    public static double findMedian() {

        if (left.size() > right.size())
            return left.peek();

        return (left.peek() + right.peek()) / 2.0;
    }
}