class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        PriorityQueue<double[]> pq = new PriorityQueue<>((a, b) -> Double.compare(b[1], a[1]));
        List<List<double[]>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            graph.get(edges[i][0]).add(new double[] { edges[i][1], succProb[i] });
            graph.get(edges[i][1]).add(new double[] { edges[i][0], succProb[i] });
        }
        double[] prob = new double[n];
        prob[start_node] = 1.0;
        pq.offer(new double[] { start_node, 1 });

        while (!pq.isEmpty()) {
            double[] entry = pq.poll();
            int curr = (int)entry[0];
            double cost = entry[1];
            if (cost < prob[curr])
                continue;
            if(curr == end_node)return cost;
            
            for (double[] edge : graph.get(curr)) {
                int neighbour = (int)edge[0];
                double newCost = cost * edge[1];
                if (newCost > prob[neighbour]) {
                    pq.offer(new double[] { neighbour, newCost });
                    prob[neighbour] = newCost;
                }
            }
        }
        return prob[end_node];
    }
}