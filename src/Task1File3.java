
import java.util.*;

class Task1File3 {

    public static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        Map<Integer, List<int[]>> graph = new HashMap<>();

        for (int[] f : flights) {
            graph.computeIfAbsent(f[0], x -> new ArrayList<>())
                    .add(new int[]{f[1], f[2]});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, src, 0});

        int[] stops = new int[n];
        Arrays.fill(stops, Integer.MAX_VALUE);

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int price = curr[0], city = curr[1], step = curr[2];

            if (city == dst) return price;
            if (step > k || step > stops[city]) continue;

            stops[city] = step;

            if (!graph.containsKey(city)) continue;

            for (int[] nei : graph.get(city)) {
                pq.offer(new int[]{price + nei[1], nei[0], step + 1});
            }
        }

        return -1;
    }
}
