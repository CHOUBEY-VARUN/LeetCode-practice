class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(b[2], a[2]));
        for (int[] point : points) {
            int x = point[0];
            int y = point[1];
            int val = (x * x) + (y * y);
            if (pq.size() < k) {
                pq.offer(new int[] { x, y, val });
            } else if (pq.size() == k) {
                int[] peek = pq.peek();
                if (val < peek[2]) {
                    pq.poll();
                    pq.offer(new int[] { x, y, val });
                } else {
                    continue;
                }
            }
        }

        int[][] result = new int[k][2];
        for (int i = 0; i < k; i++) {
            int[] point = pq.poll();
            result[i][0] = point[0];
            result[i][1] = point[1];
        }

        return result;
    }
}