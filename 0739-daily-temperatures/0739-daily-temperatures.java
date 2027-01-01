class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();
        int n = temperatures.length;
        int[] result = new int[n];
        for(int i = 0; i<n; i++){
            if(!stack.isEmpty()){
                while(!stack.isEmpty() && temperatures[stack.peekLast()] < temperatures[i]){
                    int j = stack.pollLast();
                    result[j] = i - j;   
                }
            }
            stack.offerLast(i);
        }
        return result;
    }
}