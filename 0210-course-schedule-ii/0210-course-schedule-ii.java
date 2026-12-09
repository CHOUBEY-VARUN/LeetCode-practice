class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();
        int[] indegree = new int[numCourses];
        for(int i = 0; i<numCourses; i++){graph.add(new ArrayList<>());}
        for(int[] course : prerequisites){
            int req = course[0];
            int preq = course[1];
            graph.get(preq).add(req);
            indegree[req]++;
        }
        Deque<Integer> stack = new ArrayDeque<>();
        for(int course = 0; course<numCourses; course++){
            if(indegree[course] == 0){stack.push(course);}
        }
        List<Integer> result = new ArrayList<>();
        while(!stack.isEmpty()){
            int complete = stack.pop();
            for(int neighbour : graph.get(complete)){
                indegree[neighbour]--;
                if(indegree[neighbour]==0){stack.push(neighbour);}
            }
            result.add(complete);
        }
        if(result.size()!=numCourses){return new int[]{};}
        return result.stream().mapToInt(Integer::intValue).toArray();
    }
}