package Graph;

import Graph.SocialGraph;

import java.util.*;

public class DFSConnectionFinder {

    private final SocialGraph graph;

    public DFSConnectionFinder(SocialGraph graph) {
        this.graph = graph;
    }

    public String findAllPaths(String start, String end) {

        if (!graph.containsUser(start)
                || !graph.containsUser(end)) {
            return "User not found.";
        }

        List<List<String>> allPaths = new ArrayList<>();

        dfs(start,
                end,
                new HashSet<>(),
                new ArrayList<>(),
                allPaths);

        if (allPaths.isEmpty()) {
            return "No connection paths found.";
        }

        StringBuilder builder = new StringBuilder();

        builder.append("All Connection Paths:\n\n");

        for (List<String> path : allPaths) {

            for (int i = 0; i < path.size(); i++) {

                builder.append(path.get(i));

                if (i < path.size() - 1) {
                    builder.append(" -> ");
                }
            }

            builder.append("\n");
        }

        return builder.toString();
    }

    private void dfs(String current,
                     String target,
                     Set<String> visited,
                     List<String> path,
                     List<List<String>> allPaths) {

        visited.add(current);
        path.add(current);

        if (current.equals(target)) {

            allPaths.add(new ArrayList<>(path));

        } else {

            for (String neighbor : graph.getFriends(current)) {

                if (!visited.contains(neighbor)) {

                    dfs(neighbor,
                            target,
                            visited,
                            path,
                            allPaths);
                }
            }
        }

        path.remove(path.size() - 1);
        visited.remove(current);
    }
}