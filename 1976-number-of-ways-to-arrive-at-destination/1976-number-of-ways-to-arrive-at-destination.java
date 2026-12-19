class Solution {
    public int countPaths(int n, int[][] roads) {
        List<List<int[]>> graph = new ArrayList<>();
        for(int i = 0; i<n; i++){graph.add(new ArrayList<>());}
        for(int[] road : roads){
            int a = road[0];
            int b = road[1];
            int time = road[2];
            graph.get(a).add(new int[]{b,time});
            graph.get(b).add(new int[]{a,time});
        }
        long[] time = new long[n];
        int[] ways = new int[n];
        Arrays.fill(time,Long.MAX_VALUE);
        time[0] = 0;
        ways[0] = 1;
        PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1]));
        pq.offer(new long[]{0, 0});

        while(!pq.isEmpty()){
            long[] entry = pq.poll();
            int curr = (int)entry[0];
            long cost = entry[1];
            if(cost > time[curr]){continue;}

            for(int[] neighbour : graph.get(curr)){
                int stop = neighbour[0];
                long newCost = cost + neighbour[1];
                if(newCost < time[stop]){
                    pq.offer(new long[]{stop,newCost});
                    ways[stop] = ways[curr];
                    time[stop] = newCost;
                }else if(newCost == time[stop]){
                    ways[stop] = (ways[stop] + ways[curr]) % 1_000_000_007;
                }
            }
        }
        return ways[n-1];
    }
}