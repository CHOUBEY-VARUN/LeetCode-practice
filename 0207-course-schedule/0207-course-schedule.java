
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : prerequisites) {
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
        }

        int[] state = new int[numCourses];

        for (int i = 0; i < numCourses; i++) {
            if (!result(graph, i, state)) {
                return false;
            }
        }

        return true;
    }

    public boolean result(List<List<Integer>> graph,
                          int src, int[] state) {

        // Cycle detected
        if (state[src] == 1) return false;

        // Already verified
        if (state[src] == 2) return true;

        // Start checking course
        state[src] = 1;

        // Check all prerequisites
        for (int neighbour : graph.get(src)) {
            if (!result(graph, neighbour, state)) {
                return false;
            }
        }

        // Course successfully verified
        state[src] = 2;

        return true;
    }
}
