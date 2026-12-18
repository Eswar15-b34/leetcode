/*
// Definition for a Node.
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
        if(node == null) return null;

        HashMap<Node ,Node> vis = new HashMap<>();
        Queue<Node> q = new LinkedList<>();
        vis.put(node,new Node(node.val));
        q.add(node);
        while(!q.isEmpty())
        {
            Node k = q.poll();
            for(Node l : k.neighbors)
            {
                if(!vis.containsKey(l))
                {
                    vis.put(l,new Node(l.val));
                    q.add(l);
                }
                vis.get(k).neighbors.add(vis.get(l));
            }
            
        }
        return vis.get(node);
    }
}