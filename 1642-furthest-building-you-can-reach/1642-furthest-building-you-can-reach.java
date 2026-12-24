class Solution {
    public int furthestBuilding(int[] heights, int bricks, int ladders) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        int prev = heights[0];
        for (int i = 1; i < heights.length; i++) {
            int curr = heights[i];
                if (prev >= curr) {
                    prev = curr;
                    continue;
                }
                int climb = curr - prev;
                if (minHeap.size() < ladders) {
                    minHeap.offer(climb);
                } else {
                    minHeap.offer(climb);
                    int remove = minHeap.poll();
                    bricks -= remove;
                }
            if(bricks<0)return i-1;    
            prev = curr;
        }
        return heights.length - 1;
    }
}