class Solution {
    public String foreignDictionary(String[] words) {
      Map<Character, Set<Character>> graph = new HashMap<>();
      Map<Character, Integer> indegree = new HashMap<>();

      for(String word:words){
        for(char letter : word.toCharArray()){
            graph.computeIfAbsent(letter, k -> new HashSet<>());
            indegree.putIfAbsent(letter, 0);
        }
      }

      for(int i=0;i<words.length-1;i++){
        String first = words[i];
        String second = words[i+1];

        int limit = Math.min(first.length(),second.length());

        int j=0;
        while(j<limit && first.charAt(j)==second.charAt(j)){
            j++;
        }

        if(j==limit){
            if(first.length()>second.length()){
                return "";
            }
        } else {
            char befor = first.charAt(j);
            char after = second.charAt(j);

            if(graph.get(befor).add(after)){
                indegree.put(after,indegree.get(after)+1);
            }
        }
      }

      Queue<Character> q = new ArrayDeque<>();
      for(char letter: indegree.keySet()) {
        if(indegree.get(letter)==0){
            q.offer(letter);
        }
      }

      StringBuilder ans = new StringBuilder();
      while(!q.isEmpty()){
        char curr = q.poll();
        ans.append(curr);

        for(char next:graph.get(curr)){
            int rem = indegree.get(next)-1;
            indegree.put(next,rem);

            if(rem == 0){
                q.offer(next);
            }
        }
      }

      return ans.length() == graph.size() ? ans.toString() : "";
    }
}
