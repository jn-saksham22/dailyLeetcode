/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        if(root == null) return null;
        Node leftMost = root;

        while(leftMost != null && leftMost.left != null){
            for(Node head = leftMost; head != null ; head = head.next){
                head.left.next = head.right;
                if(head.next != null){
                    head.right.next = head.next.left;
                }
            }
            leftMost = leftMost.left;
        }
        return root;
    }
}