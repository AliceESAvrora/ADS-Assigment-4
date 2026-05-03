import java.util.*;

class Task2File3 {

    public static int networkDelayTime(int[][] times, int n, int k) {
        Map<Integer, List<int[]>> graph = new HashMap<>();

        for (int[] t : times) {
            graph.computeIfAbsent(t[0], x -> new ArrayList<>())
                    .add(new int[]{t[1], t[2]});
        }

        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, k});

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int time = curr[0], node = curr[1];

            if (time > dist[node]) continue;

            if (!graph.containsKey(node)) continue;

            for (int[] nei : graph.get(node)) {
                int newTime = time + nei[1];
                if (newTime < dist[nei[0]]) {
                    dist[nei[0]] = newTime;
                    pq.offer(new int[]{newTime, nei[0]});
                }
            }
        }

        int max = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) return -1;
            max = Math.max(max, dist[i]);
        }

        return max;
    }
}