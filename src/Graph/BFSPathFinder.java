package Graph;

import Graph.SocialGraph;

import java.util.*;

public class BFSPathFinder {

    private final SocialGraph graph;

    public BFSPathFinder(SocialGraph graph) {
        this.graph = graph;
    }

    public String findShortestPath(String start, String end) {

        if (!graph.containsUser(start)
                || !graph.containsUser(end)) {
            return "User not found.";
        }

        Queue<String> queue = new LinkedList<>();
        HashSet<String> visited = new HashSet<>();
        HashMap<String, String> parent = new HashMap<>();

        queue.offer(start);
        visited.add(start);

        boolean found = false;

        while (!queue.isEmpty()) {

            String current = queue.poll();

            if (current.equals(end)) {
                found = true;
                break;
            }

            for (String neighbor : graph.getFriends(current)) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);
                    parent.put(neighbor, current);
                    queue.offer(neighbor);
                }
            }
        }

        if (!found) {
            return "No connection path found.";
        }

        List<String> path = new ArrayList<>();

        String current = end;

        while (current != null) {

            path.add(current);
            current = parent.get(current);
        }

        Collections.reverse(path);

        StringBuilder builder = new StringBuilder();

        builder.append("Shortest Path:\n\n");

        for (int i = 0; i < path.size(); i++) {

            builder.append(path.get(i));

            if (i < path.size() - 1) {
                builder.append(" -> ");
            }
        }

        builder.append("\n\nSteps: ")
                .append(path.size() - 1);

        return builder.toString();
    }
}