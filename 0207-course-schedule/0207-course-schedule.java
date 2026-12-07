class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        for(int i = 0;i<numCourses; i++){graph.add(new ArrayList<>());}
        for(int[] edge : prerequisites){graph.get(edge[0]).add(edge[1]);}
        for(int i = 0; i<numCourses; i++){
            if(hasCycle(graph,i,new int[numCourses]))return false;
        }
        return true;
    }

    public boolean hasCycle(List<List<Integer>> graph, int curr,int[] state){
        if(state[curr] == 1)return true;
        if(state[curr] == 2)return false;

        state[curr] = 1;

        for(int neighbour : graph.get(curr)){
            if(hasCycle(graph,neighbour,state))return true;
            state[neighbour] = 2;
        }

        return false;
    }
}