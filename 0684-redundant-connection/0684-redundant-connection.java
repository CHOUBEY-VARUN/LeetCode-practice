class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i <= edges.length; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            if (!hasPath(u, v, graph, new boolean[edges.length + 1])) {
                graph.get(u).add(v);
                graph.get(v).add(u);
            } else {
                return edge;
            }
        }
        return new int[] {};
    }

    public boolean hasPath(int source, int target, List<List<Integer>> graph, boolean[] visited) {
        if (source == target)
            return true;

        visited[source] = true;
        for (int neighbour : graph.get(source)) {
            if(!visited[neighbour]){
                if(hasPath(neighbour,target,graph,visited)){return true;}
            }
        }

        return false;
    }
}