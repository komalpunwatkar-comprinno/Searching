public class dfs_search {
    static class Node{
        int val;
        Node left, Right;
        Node(int val){
            this.val = val;
        }
    }

    public static void dfs(Node root){
        if(root == null){
            return;
        }

        System.out.println(root.val+"");
        dfs(root.left);
        dfs(root.Right);

    }

    public static void main(String[] args){
        Node root = new Node(1);
        root.left = new Node(2);
        root.left.left = new Node(3);
        root.Right = new Node(4);
        root.Right.Right = new Node(5);

        dfs(root);
    }
    
}
