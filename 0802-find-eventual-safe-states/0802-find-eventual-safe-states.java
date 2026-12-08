class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> terminal = new HashSet<>();
        int[] state = new int[graph.length];
        
        for(int i = 0; i<graph.length; i++){if(graph[i].length == 0){terminal.add(i);}}

        for(int i = 0; i<graph.length; i++){
            if(dfs(i,graph,terminal,state)){result.add(i);}
        }

        return result;
    }

    public boolean dfs(int node, int[][] graph, Set<Integer> terminal, int[] state){
        if(state[node] == 1)return false;
        if(terminal.contains(node) || state[node] == 2)return true;

        state[node] = 1;

        for(int i = 0; i < graph[node].length; i++){
            if(!dfs((graph[node][i]),graph,terminal,state))return false;
        }
        state[node] = 2;

        return true;
    }
}