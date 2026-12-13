/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node==null) return null;
        Map<Node, Node> copies = new HashMap<>();
        Queue<Node> q = new ArrayDeque<>();
        copies.put(node, new Node(node.val));
        q.offer(node);

        while(!q.isEmpty()){
            Node current = q.poll();
            Node currentcopy = copies.get(current);

            for(Node neighbors: current.neighbors) {
                if(!copies.containsKey(neighbors)){
                    copies.put(neighbors, new Node(neighbors.val));
                    q.offer(neighbors);
                }
                currentcopy.neighbors.add(copies.get(neighbors));
            }
        }
        return copies.get(node);
    }
}
