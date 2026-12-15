class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0; i<n; i++){graph.add(new ArrayList<>());}
        for(int[] edge : edges){
            int u = edge[0];
            int v = edge[1];

            graph.get(u).add(v);
            graph.get(v).add(u);
        }

        return hasPath(graph,source,destination,new boolean[n]);
    }

    public boolean hasPath(List<List<Integer>> graph, int src, int dst, boolean[] visited){
        if(src == dst)return true;
        visited[src] = true;

        for(int neighbour : graph.get(src)){
            if(!visited[neighbour] && hasPath(graph,neighbour,dst,visited))return true;
        }

        return false;
    }
}