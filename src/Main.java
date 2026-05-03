import java.util.*;

public class Main {
    public static void main(String[] args) {

        int[][] flights = {{0,1,100},{1,2,100},{0,2,500}};
        int res1 = Task1File3.findCheapestPrice(3, flights, 0, 2, 1);
        System.out.println("Task 1: " + res1);

        int[][] times = {{2,1,1},{2,3,1},{3,4,1}};
        int res2 = Task2File3.networkDelayTime(times, 4, 2);
        System.out.println("Task 2: " + res2);

        List<List<String>> tickets = new ArrayList<>();
        tickets.add(Arrays.asList("MUC", "LHR"));
        tickets.add(Arrays.asList("JFK", "MUC"));
        tickets.add(Arrays.asList("SFO", "SJC"));
        tickets.add(Arrays.asList("LHR", "SFO"));

        List<String> res3 = Task3File3.findItinerary(tickets);
        System.out.println("Task 3: " + res3);

        System.out.println("Task of Graphs: ");
        GraphTraversal g = new GraphTraversal();
        g.dfs("A");
        g.bfs("A");
    }
    }
