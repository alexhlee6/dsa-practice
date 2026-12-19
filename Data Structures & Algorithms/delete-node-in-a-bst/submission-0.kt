/**
 * Definition for a binary tree node.
 * class TreeNode(var `val`: Int) {
 *     var left: TreeNode? = null
 *     var right: TreeNode? = null
 * }
 */

class Solution {
    fun deleteNode(root: TreeNode?, key: Int): TreeNode? {
        if (root == null) {
            return null
        } else if (root.left == null && root.right == null) {
            return if (key == root.`val`) null else root
        }

        val leftRes = if (key < root.`val`) {
            deleteNode(root.left, key)
        } else root.left

        val rightRes = if (key > root.`val`) {
            deleteNode(root.right, key)
        } else root.right

        if (key != root.`val`) {
            root.left = leftRes
            root.right = rightRes
            return root
        }

        if (leftRes != null && leftRes.right == null) {
            leftRes.right = rightRes
            return leftRes
        }
        if (rightRes != null && rightRes.left == null) {
            rightRes.left = leftRes
            return rightRes
        }
        if (leftRes != null) {
            insertNode(leftRes, rightRes)
            return leftRes
        } else {
            insertNode(rightRes!!, leftRes)
            return rightRes
        }
    }

    fun insertNode(root: TreeNode, node: TreeNode?) {
        if (node == null) {
            return
        } 
        if (root.`val` > node.`val`) {
            if (root.left == null) {
                root.left = node
                return 
            }
            insertNode(root.left!!, node)
        }

        if (root.`val` < node.`val`) {
            if (root.right == null) {
                root.right = node
                return 
            }
            insertNode(root.right!!, node)
        }
    }
}
