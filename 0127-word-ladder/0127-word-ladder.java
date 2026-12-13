class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        if(!wordList.contains(endWord))return 0;
        Set<String> dict = new HashSet<>();
        for(String word : wordList){dict.add(word);}
        
        Set<String> visited = new HashSet<>();
        int result = 1;
        Deque<String> q = new ArrayDeque<>();
        q.offerFirst(beginWord);
        visited.add(beginWord);
        String curr = beginWord;

        while(!q.isEmpty()){
            int size = q.size();
            while(size > 0){
                curr = q.pollFirst();
                if(curr.equals(endWord))return result;
                List<String> neighbours = options(curr,dict);
                for(String word : neighbours){
                    if(visited.contains(word))continue;
                    q.offerLast(word);
                    visited.add(word);
                    }
                    size--;
            }
            result++;
        }
        return curr.equals(endWord)?result:0;
    }

    public List<String> options(String word, Set<String> dict){
        List<String> result = new ArrayList<>();
        char[] arr = word.toCharArray();

        for(int i = 0; i<arr.length; i++){
            char orignal = arr[i];
            for(char c = 'a'; c<='z'; c++){
                if(orignal == c){continue;}
                arr[i] = c;
                String neighbour = new String(arr);
                if(dict.contains(neighbour)){result.add(neighbour);}
            }
            arr[i] = orignal;
        }
        return result;
    }
}