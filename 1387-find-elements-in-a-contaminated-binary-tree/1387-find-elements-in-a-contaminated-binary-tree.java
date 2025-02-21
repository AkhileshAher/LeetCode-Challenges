class TreeNode 
{
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() 
    {
    }

    TreeNode(int val) 
    {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) 
    {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

class FindElements 
{
    Set<Integer> s;

    public FindElements(TreeNode root) 
    {
        s = new HashSet<>();
        r(root, 0);
    }

    public void r(TreeNode node, int v) 
    {
        if (node == null) 
        {
            return;
        }

        node.val = v;
        s.add(v);

        r(node.left, 2 * v + 1);
        r(node.right, 2 * v + 2);
    }

    public boolean find(int t) 
    {
        return s.contains(t);
    }
}
