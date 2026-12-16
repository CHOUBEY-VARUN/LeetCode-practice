class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] time : times) {
            int src = time[0];
            int dst = time[1];
            int cost = time[2];

            graph.get(src).add(new int[] { dst, cost });
        }
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        pq.offer(new int[] { k, 0 });

        while (!pq.isEmpty()) {
            int[] entry = pq.poll();
            int curr = entry[0];
            int cost = entry[1];

            if (cost > dist[curr])
                continue;

            for (int[] edge : graph.get(curr)) {
                int neighbour = edge[0];
                int newCost = cost + edge[1];

                if (newCost < dist[neighbour]) {
                    dist[neighbour] = newCost;
                    pq.offer(new int[] { neighbour, newCost });
                }
            }
        }
        int result = 0;
        for(int i = 1; i<=n; i++){result = Math.max(result,dist[i]);}
        return result==Integer.MAX_VALUE?-1:result;
    }
}