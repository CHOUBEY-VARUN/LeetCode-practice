class Solution {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int i = 1; i < heights.length; i++) {
            if (heights[i-1] >= heights[i]) {
                heights[i-1] = heights[i];
                continue;
            }
            int climb = heights[i]-heights[i-1];
            minHeap.offer(climb);
            if (minHeap.size() > ladders) {
                int remove = minHeap.poll();
                bricks -= remove;
            }
            if (bricks < 0)
                return i - 1;
        }
        return heights.length - 1;
    }
}