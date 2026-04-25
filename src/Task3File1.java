import java.util.*;

public class Task3File1 {

    static int time = 0;

    static Map<Integer, List<int[]>> tweets = new HashMap<>();
    static Map<Integer, Set<Integer>> follows = new HashMap<>();

    public static void initUser(int userId) {
        tweets.putIfAbsent(userId, new ArrayList<>());
        follows.putIfAbsent(userId, new HashSet<>());
    }

    public static void postTweet(int userId, int tweetId) {
        initUser(userId);
        tweets.get(userId).add(new int[]{time++, tweetId});
    }

    public static void follow(int followerId, int followeeId) {
        initUser(followerId);
        initUser(followeeId);
        follows.get(followerId).add(followeeId);
    }

    public static void unfollow(int followerId, int followeeId) {
        if (follows.containsKey(followerId)) {
            follows.get(followerId).remove(followeeId);
        }
    }

    public static List<Integer> getNewsFeed(int userId) {
        initUser(userId);

        PriorityQueue<int[]> pq =
                new PriorityQueue<>((a, b) -> b[0] - a[0]);

        Set<Integer> users = new HashSet<>(follows.get(userId));
        users.add(userId);

        for (int u : users) {
            for (int[] t : tweets.get(u)) {
                pq.add(t);
            }
        }

        List<Integer> res = new ArrayList<>();

        int count = 0;
        while (!pq.isEmpty() && count < 10) {
            res.add(pq.poll()[1]);
            count++;
        }

        return res;
    }
}