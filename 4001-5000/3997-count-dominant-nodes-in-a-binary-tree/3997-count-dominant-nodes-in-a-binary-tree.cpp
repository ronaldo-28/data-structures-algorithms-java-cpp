/**
 * Definition for a binary tree node.
 * struct TreeNode {
 *     int val;
 *     TreeNode *left;
 *     TreeNode *right;
 *     TreeNode() : val(0), left(nullptr), right(nullptr) {}
 *     TreeNode(int x) : val(x), left(nullptr), right(nullptr) {}
 *     TreeNode(int x, TreeNode *left, TreeNode *right) : val(x), left(left), right(right) {}
 * };
 */
class Solution 
{
    int countNodes(TreeNode *node, int &count)
    {
        int maxSubtree {};
        
        if (!node)
           return 0;
        
        maxSubtree = max(countNodes(node->left, count), countNodes(node->right, count));
        
        if (node->val >= maxSubtree)
            count++;
        
        return max(node->val, maxSubtree);
    }
    
public:
    int countDominantNodes(TreeNode* root) 
    {
        int count {};
        
        countNodes(root, count);
        
        return count;
    }
};