package Graph;

import java.util.*;

public class SocialGraph {

    private final HashMap<String, HashSet<String>> adjacencyList;

    public SocialGraph() {
        adjacencyList = new HashMap<>();
    }

    public boolean addUser(String userName) {

        if (adjacencyList.containsKey(userName)) {
            return false;
        }

        adjacencyList.put(userName, new HashSet<>());
        return true;
    }

    public boolean addFriendship(String user1, String user2) {

        if (!adjacencyList.containsKey(user1)
                || !adjacencyList.containsKey(user2)) {
            return false;
        }

        if (user1.equals(user2)) {
            return false;
        }

        if (adjacencyList.get(user1).contains(user2)) {
            return false;
        }

        adjacencyList.get(user1).add(user2);
        adjacencyList.get(user2).add(user1);

        return true;
    }

    public HashMap<String, HashSet<String>> getGraph() {
        return adjacencyList;
    }

    public Set<String> getFriends(String user) {
        return adjacencyList.getOrDefault(user, new HashSet<>());
    }

    public boolean containsUser(String user) {
        return adjacencyList.containsKey(user);
    }

    public String displayNetwork() {

        if (adjacencyList.isEmpty()) {
            return "No friendship data available.";
        }

        StringBuilder builder = new StringBuilder();

        for (String user : adjacencyList.keySet()) {

            builder.append(user)
                    .append(" -> ")
                    .append(adjacencyList.get(user))
                    .append("\n");
        }

        return builder.toString();
    }

    public int getTotalUsers() {
        return adjacencyList.size();
    }

    public int getTotalFriendships() {

        int total = 0;

        for (String user : adjacencyList.keySet()) {
            total += adjacencyList.get(user).size();
        }

        return total / 2;
    }

    public String getMostConnectedUser() {

        String result = "None";
        int max = -1;

        for (String user : adjacencyList.keySet()) {

            int size = adjacencyList.get(user).size();

            if (size > max) {
                max = size;
                result = user;
            }
        }

        return result;
    }

    public String searchUser(String user) {

        if (!adjacencyList.containsKey(user)) {
            return "User not found.";
        }

        StringBuilder builder = new StringBuilder();

        builder.append("User: ")
                .append(user)
                .append("\n\nFriends:\n");

        if (adjacencyList.get(user).isEmpty()) {

            builder.append("No friends yet.");

        } else {

            for (String friend : adjacencyList.get(user)) {

                builder.append("- ")
                        .append(friend)
                        .append("\n");
            }
        }

        return builder.toString();
    }
}