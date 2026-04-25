import java.util.*;

public class Task4File1 {

    public static int taskScheduler(char[] tasks, int n) {

        Map<Character, Integer> freq = new HashMap<>();

        for (char c : tasks) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        PriorityQueue<Integer> pq =
                new PriorityQueue<>(Collections.reverseOrder());

        pq.addAll(freq.values());

        int time = 0;

        Queue<int[]> cooldown = new LinkedList<>();

        while (!pq.isEmpty() || !cooldown.isEmpty()) {

            time++;


            while (!cooldown.isEmpty() && cooldown.peek()[1] <= time) {
                pq.add(cooldown.poll()[0]);
            }

            if (!pq.isEmpty()) {
                int val = pq.poll() - 1;

                if (val > 0) {
                    cooldown.add(new int[]{val, time + n});
                }
            }
        }

        return time;
    }
}
