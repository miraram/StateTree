
import java.util.ArrayList;
/**
 *	Binary Tree of Comparable values.
 *	The tree only has unique values. It does not add duplicate values.
 *	
 *	@author	Mira Ram
 *	@since 5/20/25
 */
public class BinaryTree<E extends Comparable<E>> {

	private TreeNode<E> root;		// the root of the tree
	
	private final int PRINT_SPACES = 3;	// print spaces between tree levels
										// used by printTree()
	
	/**	constructor for BinaryTree */
	public BinaryTree() { }
	
	/**	Field accessors and modifiers */
	
	/** This is the accessor method for the root field variable. 
	 */
	public TreeNode<E> getRoot(){
		return root; 
	}
	
	/** This is the setter method for the root field variable. 
	 */
	public void setRoot(TreeNode<E> node){
		root = node; 
	}
	
	/**	Add a node to the tree
	 *	@param value		the value to put into the tree
	 *  ***********
	 * 	This method contains calls to the iterative and the recursive add helper methods - one or
	 * 	the other can be commented.
	 */

	public void add(E value) {
		//addHelperIterative(value);
		addHelperRecursive(value);
	}

	/** This is the iterative version helper method for the add method
	 * @param value this is the value of the node that needs to be added
	 */
	///////////////////////////////////////////////
	public void addHelperIterative(E value) {
		if (value == null){
			return;
		}
		if (root == null){
			root = new TreeNode<E>(value);
			return; 
		}
		TreeNode<E> holder = root;

		TreeNode<E> newNode = new TreeNode<E>(value);
		while (holder != null){
			if (value.compareTo(holder.getValue()) < 0){
				if (holder.getLeft() == null){
					holder.setLeft(newNode);
					return;
				}
				holder = holder.getLeft();
			}
			else {
				if (holder.getRight() == null){
					holder.setRight(newNode);
					return;
				}
				holder = holder.getRight();
			}
		}
	}
	
	//////////////////////////////////////////////
	
	/**	Field accessors and modifiers */
	
	/**	Add a node to the tree
	 *	@param value		the value to put into the tree
	 * 	***********
	 * 	This is the recursive version of the add method which can be called from the add method
	 */

	public void addHelperRecursive(E value){
		if (value == null){
			return;
		}
		root = addRecursive(root, value);
	}

	/** This is the recursive version helper method for the recursive version of the add method
	 * @param value this is the value of the node that needs to be added
	 * @param node - the root node of the Binary Tree
	 */
	public TreeNode<E> addRecursive(TreeNode<E> node, E value) {
		if (node == null){
			return new TreeNode<E>(value);
		}
		if (value.compareTo(node.getValue()) < 0){
			node.setLeft(addRecursive(node.getLeft(), value));
		}
		else {
			node.setRight(addRecursive(node.getRight(), value));
		}
		return node;
	}
	
	
	/**
	 *	This method preints the binary trees values in order
	 */
	public void printInorder() {
		printInorderHelper(root);
	}

	/** This is the helper method for print inorder and it uses recursion to traverse
	 * through the binary tree.
	 * @param node this is the root node of the binary tree
	 */
	public void printInorderHelper(TreeNode<E> node){
		if (node == null){
			return; 
		}
		else {
			printInorderHelper(node.getLeft());
			System.out.print(node.getValue() + " ");
			printInorderHelper(node.getRight());
		}
	}
	
	/**
	 *	This method Prints Binary Tree Preorder
	 */

	public void printPreorder() {
		printPreorderHelper(root);
	}
	/** This is the helper method for print preorder and it uses recursion to traverse
	 * through the binary tree.
	 * @param node this is the root node of the binary tree
	 */
	public void printPreorderHelper(TreeNode<E> node) {
		if (node == null){
			return; 
		}
		else {
			System.out.print(node.getValue() + " ");
			printPreorderHelper(node.getLeft());
			printPreorderHelper(node.getRight());
		}
	}
	
	/**
	 *	This method Prints Binary Tree Postorder
	 */
	public void printPostorder() {
		printPostorderHelper(root);
	}
	/** This is the helper method for print inorder and it uses recursion to traverse
	 * through the binary tree.
	 * @param node this is the root node of the binary tree
	 */
	public void printPostorderHelper(TreeNode<E> node) {
		if (node == null){
			return; 
		}
		else {
			printPostorderHelper(node.getLeft());
			printPostorderHelper(node.getRight());
			System.out.print(node.getValue() + " ");
		}
	}
		
	/**	This method Returns a balanced version of this binary tree
	 *	@return		the balanced tree
	 */
	public BinaryTree<E> makeBalancedTree() {
		BinaryTree<E> balancedTree = new BinaryTree<E>();
		ArrayList<E> values = new ArrayList<E>();
		addValues(values, root);
		balancedTree.setRoot(makeTreeRecursive(values, 0, values.size() - 1));
		return balancedTree;
	}
	
	/**	This is a helper method to actually construct a new binary tree using recursion,
	 * it keeps splitting the array of ordered values 
	 *	@return		the balanced tree
	 */
	public TreeNode<E> makeTreeRecursive(ArrayList<E> valueList, int start, int end) {
		if (start > end){
			return null; 
		}
		int mid = (start + end)/2;
		TreeNode<E> node = new TreeNode<E>(valueList.get(mid));
		node.setLeft(makeTreeRecursive(valueList, start, mid-1));
		node.setRight(makeTreeRecursive(valueList, mid+1, end));
		return node; 
	}
	
	/**	This is a helper method for the makeBalancedTree method  which
	 * adds all the values of the binary tree into an arraylist
	 *
	 *	@param	valueList 	the arrayList to add values
	 *  @param	node	the binary tree to get the values from
	 */
	public void addValues(ArrayList<E> valueList, TreeNode<E> node){
		if (node == null){
			return; 
		}
		else {
			addValues(valueList, node.getLeft());
			valueList.add(node.getValue());
			addValues(valueList, node.getRight());
		} 
	}
	
	/**
	 *	Remove value from Binary Tree
	 *	@param value		the value to remove from the tree
	 *	Precondition: value exists in the tree
	 */
	public void remove(E value) {
		root = remove(root, value);
	}
	/**
	 *	This is the helper mehtod for the remove method of this calss
	 *	@param node			the root of the subtree
	 *	@param value		the value to remove from the subtree
	 *	@return				TreeNode that connects to parent
	 */
	public TreeNode<E> remove(TreeNode<E> node, E value) {
		TreeNode<E> current = node;
		TreeNode<E> parent = null;
		TreeNode<E> next = null;
		String direction = "";
		while (!current.getValue().equals(value)){ // current will never = null since precondition guarantees the value exists
			if (value.compareTo(current.getValue()) > 0 ){
				parent = current;
				direction = "right";
				current = current.getRight();
			}
			else{
				parent = current;
				direction = "left";
				current = current.getLeft();
			}
		}
		//if (parent == null){
			//return node;
		//}
		if (current.getLeft() == null && current.getRight() == null){ //value node is a leaf
			if (direction.equals("right")){
				parent.setRight(null);
			}
			else {
				parent.setLeft(null);
			}
			return node;
		}
		else if ((current.getLeft() != null && current.getRight() == null) || (current.getLeft() == null && current.getRight() != null)){
			if (current.getLeft() == null){
				next = current.getRight();
			}
			else {
				 next = current.getLeft();
			}
			if (direction.equals("right")){
				parent.setRight(next);
			}
			else {
				parent.setLeft(next);
			}
			return node;

		}
		else { // both subtrees are not equal to null --> the node that needs to be removed has left and right subtrees
			TreeNode<E> leftSub = current.getLeft();
			TreeNode<E> min = current.getRight();
			TreeNode<E> minParent = current;
			TreeNode<E> rightSub = null;
			while(min.getLeft() != null){
				minParent = min;
				min = min.getLeft();
			}

			if (minParent == current){
				rightSub = min.getRight();
			}
			else {
				rightSub = current.getRight();
				minParent.setLeft(null);
			}
			min.setLeft(leftSub);
			min.setRight(rightSub);
			if (parent == null){
				return min;
			}
			else {
				if (direction.equals("right")) {
					parent.setRight(min);
				}
				else if (direction.equals("left")){
					parent.setLeft(min);
				}
				return node;
			}


		}

	}

	
	/*

	/*******************************************************************************/	
	/********************************* Utilities ***********************************/	
	/*******************************************************************************/	
	/**
	 *	Print binary tree
	 *	///@param root		root node of binary tree
	 *
	 *	Prints in vertical order, top of output is right-side of tree,
	 *			bottom is left side of tree,
	 *			left side of output is root, right side is deepest leaf
	 *	Example Integer tree:
	 *			  11
	 *			/	 \
	 *		  /		   \
	 *		5			20
	 *				  /	  \
	 *				14	   32
	 *
	 *	would be output as:
	 *
	 *				 32
	 *			20
	 *				 14
	 *		11
	 *			5
	 ***********************************************************************/
	public void printTree() {
		printLevel(root, 0);
	}
	
	/**
	 *	Recursive node printing method
	 *	Prints reverse order: right subtree, node, left subtree
	 *	Prints the node spaced to the right by level number
	 *	@param node		root of subtree
	 *	@param level	level down from root (root level = 0)
	 */
	private void printLevel(TreeNode<E> node, int level) {
		if (node == null) return;
		// print right subtree
		printLevel(node.getRight(), level + 1);
		// print node: print spaces for level, then print value in node
		for (int a = 0; a < PRINT_SPACES * level; a++) System.out.print(" ");
		System.out.println(node.getValue());
		// print left subtree
		printLevel(node.getLeft(), level + 1);
	}
	
	
}
