import java.util.*;

class GraphTraversal {

    private Map<String, List<String>> graph = new HashMap<>();

    public GraphTraversal() {
        graph.put("A", Arrays.asList("C","B","D"));
        graph.put("B", Arrays.asList("A","C","E","G"));
        graph.put("C", Arrays.asList("A","B","D"));
        graph.put("D", Arrays.asList("C","A"));
        graph.put("E", Arrays.asList("G","F","B"));
        graph.put("F", Arrays.asList("G","E"));
        graph.put("G", Arrays.asList("F","B"));
    }

    public void dfs(String start) {
        Set<String> visited = new HashSet<>();
        System.out.print("DFS: ");
        dfsHelper(start, visited);
        System.out.println();
    }

    private void dfsHelper(String node, Set<String> visited) {
        if (visited.contains(node)) return;

        visited.add(node);
        System.out.print(node + " ");

        for (String nei : graph.get(node)) {
            dfsHelper(nei, visited);
        }
    }

    public void bfs(String start) {
        Set<String> visited = new HashSet<>();
        Queue<String> q = new LinkedList<>();

        q.add(start);
        visited.add(start);

        System.out.print("BFS: ");

        while (!q.isEmpty()) {
            String node = q.poll();
            System.out.print(node + " ");

            for (String nei : graph.get(node)) {
                if (!visited.contains(nei)) {
                    visited.add(nei);
                    q.add(nei);
                }
            }
        }
        System.out.println();
    }
}