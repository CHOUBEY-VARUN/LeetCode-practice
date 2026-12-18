class Solution {
    public int minimumEffortPath(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;
        int[][] effort = new int[rows][cols];
        for (int[] row : effort) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        effort[0][0] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[2], b[2]));
        pq.offer(new int[] { 0, 0, 0 });

        while (!pq.isEmpty()) {
            int[] entry = pq.poll();
            int r = entry[0];
            int c = entry[1];
            int cost = entry[2];
            if(r == rows-1 && c == cols-1)return cost;
            if (cost > effort[r][c]) continue;

            List<int[]> neighbours = getNeighbours(r, c, rows, cols);
            for (int[] neighbour : neighbours) {
                int nr = neighbour[0];
                int nc = neighbour[1];
                int newEffort = Math.max(cost, Math.abs(heights[r][c] - heights[nr][nc]));
                if (newEffort < effort[nr][nc]) {
                    effort[nr][nc] = newEffort;
                    pq.offer(new int[] { nr, nc, newEffort });
                }
            }
        }
        return effort[rows - 1][cols - 1];
    }

    public List<int[]> getNeighbours(int r, int c, int rows, int cols) {
        List<int[]> result = new ArrayList<>();

        if (r - 1 >= 0) {
            result.add(new int[] { r - 1, c });
        }
        if (c - 1 >= 0) {
            result.add(new int[] { r, c - 1 });
        }
        if (r + 1 < rows) {
            result.add(new int[] { r + 1, c });
        }
        if (c + 1 < cols) {
            result.add(new int[] { r, c + 1 });
        }

        return result;
    }

}