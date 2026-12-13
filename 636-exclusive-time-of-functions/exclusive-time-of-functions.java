class Solution {
    public int[] exclusiveTime(int n, List<String> logs) {
        int[] result = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        int prev = 0;

        for(String log:logs) {
            String[] parts = log.split(":");
            int id = Integer.parseInt(parts[0]);
            int time = Integer.parseInt(parts[2]);

            if(parts[1].equals("start")){
                if(!stack.isEmpty()){
                    result[stack.peek()] += time - prev;
                }

                stack.push(id);
                prev=time;
            } else {
                int findid = stack.pop();
                result[findid] += time - prev + 1;
                prev = time + 1;
            }
        }
        return result;
    }
}
