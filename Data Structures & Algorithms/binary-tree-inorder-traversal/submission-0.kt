/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun inorderTraversal(root: TreeNode?, result: MutableList<Int> = mutableListOf()): List<Int> {
        if (root == null) {
            return result
        } else if (root.left == null && root.right == null) {
            result.add(root.`val`)
            return result
        }

        root.left?.let { inorderTraversal(it, result) }
        result.add(root.`val`)
        root.right?.let { inorderTraversal(it, result) }
        return result
    }
}
