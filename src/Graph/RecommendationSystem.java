package Graph;

import java.util.*;

public class RecommendationSystem {

    private final SocialGraph graph;

    public RecommendationSystem(SocialGraph graph) {
        this.graph = graph;
    }

    public String getFriendRecommendations(String user) {

        if (!graph.containsUser(user)) {
            return "User not found.";
        }

        HashMap<String, Integer> recommendations = new HashMap<>();

        Set<String> directFriends = graph.getFriends(user);

        for (String friend : directFriends) {

            Set<String> friendsOfFriend = graph.getFriends(friend);

            for (String candidate : friendsOfFriend) {

                if (!candidate.equals(user)
                        && !directFriends.contains(candidate)) {

                    recommendations.put(
                            candidate,
                            recommendations.getOrDefault(candidate, 0) + 1
                    );
                }
            }
        }

        if (recommendations.isEmpty()) {
            return "No recommendations available.";
        }

        List<Map.Entry<String, Integer>> sortedList =
                new ArrayList<>(recommendations.entrySet());

        sortedList.sort((a, b) -> b.getValue() - a.getValue());

        StringBuilder builder = new StringBuilder();

        builder.append("Recommended Friends for ")
                .append(user)
                .append(":\n\n");

        for (Map.Entry<String, Integer> entry : sortedList) {

            builder.append(entry.getKey())
                    .append(" (")
                    .append(entry.getValue())
                    .append(" mutual friends)\n");
        }

        return builder.toString();
    }

    public String getMutualFriends(String user1, String user2) {

        if (!graph.containsUser(user1)
                || !graph.containsUser(user2)) {
            return "One or both users not found.";
        }

        Set<String> friends1 = graph.getFriends(user1);
        Set<String> friends2 = graph.getFriends(user2);

        List<String> mutual = new ArrayList<>();

        for (String friend : friends1) {

            if (friends2.contains(friend)) {
                mutual.add(friend);
            }
        }

        if (mutual.isEmpty()) {
            return "No mutual friends found.";
        }

        StringBuilder builder = new StringBuilder();

        builder.append("Mutual Friends between ")
                .append(user1)
                .append(" and ")
                .append(user2)
                .append(":\n\n");

        for (String name : mutual) {

            builder.append("- ")
                    .append(name)
                    .append("\n");
        }

        return builder.toString();
    }
}