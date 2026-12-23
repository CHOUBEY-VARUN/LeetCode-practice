class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a,b)->b-a);
        for(int stone : stones){pq.offer(stone);}

        while(pq.size()>1){
            int i = pq.poll();
            int j = pq.poll();
            if(i == j){
                continue;
            }else{
                pq.offer(Math.abs(i-j));
            }
        }

        return pq.isEmpty()?0:pq.poll();
    }
}