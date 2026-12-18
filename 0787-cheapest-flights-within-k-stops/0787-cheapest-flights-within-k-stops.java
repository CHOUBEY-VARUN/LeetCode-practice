class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> graph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] flight : flights) {
            graph.get(flight[0]).add(new int[] { flight[1], flight[2] });
        }

        int[][] dist = new int[n][k + 2];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        dist[src][0] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(a[1], b[1]));

        pq.offer(new int[] { src, 0, 0 });

        while (!pq.isEmpty()) {
            int[] entry = pq.poll();
            int curr = entry[0];
            int cost = entry[1];
            int currFlights = entry[2];

            if (cost > dist[curr][currFlights])
                continue;
            if (curr == dst)
                return cost;
            if (currFlights == k + 1)
                continue;

            for (int[] neighbour : graph.get(curr)) {
                int nextCity = neighbour[0];
                int price = neighbour[1];

                int newCost = cost + price;
                int newFlights = currFlights + 1;

                if (newCost < dist[nextCity][newFlights]) {
                    dist[nextCity][newFlights] = newCost;
                    pq.offer(new int[] { nextCity, newCost, newFlights });
                }
            }
        }

        return -1;
    }
}