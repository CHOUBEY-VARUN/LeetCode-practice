class Solution {
    public int maxEvents(int[][] events) {
        Arrays.sort(events, (a, b) -> Integer.compare(a[0], b[0]));
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        int day = 0, i = 0, result = 0;

        while (i < events.length || !heap.isEmpty()) {
            if (heap.isEmpty()) {
                day = events[i][0];
            }
            while(i<events.length && events[i][0]<=day){
                heap.offer(events[i][1]);
                i++;
            }

            while(!heap.isEmpty() && heap.peek() < day){
                heap.poll();
            }

            if(!heap.isEmpty()){
                heap.poll();
                result++;
                day++;
            }
        }
        return result;
    }
}