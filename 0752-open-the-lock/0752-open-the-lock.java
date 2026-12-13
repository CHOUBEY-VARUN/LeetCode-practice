class Solution {
    public List<String> getNeighbours(String combination) {
        List<String> result = new ArrayList<>();
        char[] num = combination.toCharArray();

        for (int i = 0; i < num.length; i++) {
            int digit = num[i] - '0';

            num[i] = (char) (((digit + 1) % 10) + '0');
            result.add(new String(num));

            num[i] = (char) (((digit + 9) % 10) + '0');
            result.add(new String(num));

            num[i] = (char) (digit + '0');
        }

        return result;
    }

    public int openLock(String[] deadends, String target) {
        Set<String> dead = new HashSet<>();
        for (String deadend : deadends) {
            dead.add(deadend);
        }
        if(dead.contains("0000"))return -1;

        Deque<String> q = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        q.offerLast("0000");
        visited.add("0000");

        int moves = 0;

        while(!q.isEmpty()){
            int size = q.size();
            while(size > 0){
                String curr = q.pollFirst();
                if(curr.equals(target))return moves;
                List<String> combinations = getNeighbours(curr);
                for(String code : combinations){
                    if(dead.contains(code) || visited.contains(code)){continue;}
                    q.offerLast(code);
                    visited.add(code);
                }
                size--;
            }
            moves++;
        }
        return -1;
    }
}