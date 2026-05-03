import java.util.*;

class Task3File3 {

    public static List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> graph = new HashMap<>();

        for (List<String> t : tickets) {
            graph.computeIfAbsent(t.get(0), x -> new PriorityQueue<>())
                    .offer(t.get(1));
        }

        LinkedList<String> result = new LinkedList<>();
        dfs("JFK", graph, result);
        return result;
    }

    private static void dfs(String node, Map<String, PriorityQueue<String>> graph, LinkedList<String> result) {
        PriorityQueue<String> pq = graph.get(node);

        while (pq != null && !pq.isEmpty()) {
            dfs(pq.poll(), graph, result);
        }

        result.addFirst(node);
    }
}