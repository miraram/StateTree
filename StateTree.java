import java.util.Scanner;
import java.util.ArrayList;

/**
 *	The driver program for creating and manipulating
 *	a binary tree of state information.
 *
 *	@author	Mira Ram
 *	@since	5/20/25
 */
public class StateTree
{
	// Fields
	private BinaryTree<State> bTree;
	private final String IN_FIlE = "states2.txt";	// input file
	
	public StateTree() {
		bTree = new BinaryTree<>();
	}
	
	public static void main ( String [] args )
	{
		StateTree treeOrder = new StateTree();
		treeOrder.mainMenu();
	}
 
	public void mainMenu ()
	{
		String choice;

		do
		{
			System.out.println("Binary Tree algorithm menu\n");
			System.out.println("(1) Read Data from a file");
			System.out.println("(2) Print the list");
			System.out.println("(3) Search the list");
			System.out.println("(4) Delete node");
			System.out.println("(5) Count nodes");
			System.out.println("(6) Clear the list");
			System.out.println("(7) Print the level");
			System.out.println("(8) Print depth of tree");
			System.out.println("(Q) Quit\n");
			choice = Prompt.getString("Choice");
			System.out.println();

			if ('1' <= choice.charAt(0) && choice.charAt(0) <= '8')
			{
				switch (choice.charAt(0))
				{
					case '1' :	
						loadData();
						break;
					case '2' :
						System.out.println();
						System.out.println("The tree printed inorder\n");
						printList();
						System.out.println();
						break;
					case '3' :
						find();
						break;
					case '4' :
						delete();
						break;
					case '5' :
						System.out.println("Number of nodes = " + size(bTree.getRoot()));
						System.out.println();
						break;
					case '6' :
						clear();
						break;
					case '7' :
						printLevel();
						break;
					case '8' :
						if (depth(bTree.getRoot(), -1) > -1)
							System.out.println("Depth of tree = " + depth(bTree.getRoot(), -1));
						else
							System.out.println("Tree empty");
						System.out.println();
						break;
				}
			}
		}
		while (choice.charAt(0) != 'Q' && choice.charAt(0) != 'q');
	}
	
	/**	Load the data into the binary tree */
	public void loadData() {
		ArrayList<State> states = new ArrayList<State>();
		Scanner s = FileUtils.openToRead(IN_FIlE);
		while(s.hasNextLine()) {
			String p1 = s.next();
			String p2 = s.next();
			int p3 = s.nextInt(); 
			int p4 = s.nextInt(); 
			int p5 = s.nextInt(); 
			String p6 = s.next(); 
			int p7 = s.nextInt(); 
			int p8 = s.nextInt(); 
			int p9 = s.nextInt();
			State st = new State(p1, p2, p3, p4, p5, p6, p7, p8, p9);
			states.add(st);
			
		}
		TreeNode<State> n = new TreeNode<State>(states.get(0));
			bTree.setRoot(n);
			for (int i = 1; i < states.size(); i++) {
				bTree.add(states.get(i));
			}
		System.out.println("Database " + IN_FIlE + " is loaded !!");
		System.out.println("\n");
	}


	
	/**	Find the node in the tree */
	public void printList() {
		System.out.println("\n");
		if (bTree != null)
			visit(bTree.getRoot());

	}
	
	/**	This is the helper method for printList that recursively adds all the states to the 
	 * statesToPrint arrayList in order 
	 * @param node this is the root of the binary tree
	 * */
	public void visit(TreeNode<State> node) {
		if (node == null) {
			return;
		}
		visit(node.getLeft());
		System.out.println(node.getValue().toString());
		visit(node.getRight());
	}
	
	/**	This method finds the rest of the information of a state given the name 
	 * ///@param node this is the root of the binary tree
	 * */

	public void find() {
		TreeNode<State> current = bTree.getRoot(); 
		String name = Prompt.getString("\nEnter state name to search (Q to quit)");
		for (int i = 0; i < name.length(); i++){
			if (name.charAt(i) == ' '){
				name = name.substring(0, i) + "_" + name.substring(i+1);
			}
		}
		if (name.equalsIgnoreCase("Q")){
			return; 
		}
		else {
			while(current != null && current.getValue().getName().compareToIgnoreCase(name) != 0){
				if (name.compareToIgnoreCase(current.getValue().getName()) < 0){
					current = current.getLeft();
				}
				else {
					current = current.getRight();
				}
				
			}
			if (current == null){
				System.out.println(name + " not found");
				System.out.println("\n");
			}
			else {
				System.out.println(current.getValue().toString());
			}
		}
		find();
	}
	
	
	/**	Returns the number of nodes in the subtree - recursive
	 *	@param node		the root of the subtree
	 *	@return			the number of nodes in the subtree
	 */
	public int size(TreeNode<State> node) {
		ArrayList<State> stateList = new ArrayList<State>();
		if (node == null){
			return 0; 
		}
		else {
			visit(stateList, node);
			return stateList.size(); 
		}
	}
	
	/** This is the helper method of the size method, and adds all the values to a given arraylist
	 *	@param listToAddTo		the list to add the values to
	 * @param n is the current root/node
	 *	@return			the number of nodes in the subtree
	 */
	public void visit(ArrayList<State> listToAddTo, TreeNode<State> n) {
		if (n == null){
			return;
		}
		visit(listToAddTo, n.getLeft());
		listToAddTo.add(n.getValue());
		visit(listToAddTo, n.getRight());
	}
	
	/**	Clear out the binary tree */
	public void clear() {
		bTree.setRoot(null);
	}
	
	/**	Print the level requested */
	public void printLevel() {
		String choice = Prompt.getString("Enter level value to print (-1 to quit)");
		while (!choice.equals("-1")){
			ArrayList<State> names = new ArrayList<State>();
			getStatesFromLevel(names, Integer.parseInt(choice), bTree.getRoot(), 0);
			System.out.println("Level " + choice);
			for (int i = 0; i < names.size(); i++){
				System.out.print(names.get(i).getName() + "\t" );
			}
			System.out.println("\n");
			choice = Prompt.getString("Enter level value to print (-1 to quit)");
		}
	}
	
	/**	This is the helper method for print level that  */
	public void getStatesFromLevel(ArrayList<State> result, int level, TreeNode<State> node, int count) {
		if (node == null){
			return;
		}
		getStatesFromLevel(result, level, node.getLeft(), count+1);
		if (count == level){
			result.add(node.getValue());
		}
		getStatesFromLevel(result, level, node.getRight(), count+1);
	}
	
	/**	Returns the depth of the subtree - recursive
	 *	@param node		the root of the subtree
	 *	@return			the depth of the subtree
	 */
	public int depth(TreeNode<State> node, int depth) {
		int maxLevel = 0;
		if (node == null){
			System.out.println("Tree empty");
			return 0;
		}
		else {
			for (int i = 0; i < size(bTree.getRoot()); i++){
				ArrayList<State> values = new ArrayList<State>();
				getStatesFromLevel(values, i, bTree.getRoot(), 0);
				if (values.size() != 0){
					maxLevel = i;
				}
			}
		}
		return maxLevel; 
	}
	
	/**	This is a helper method to get the level of the given node */
	public int getLevel(TreeNode<State> node) {
		TreeNode<State> current = bTree.getRoot();
		int level = 0;
		while(current != null && current.getValue().compareTo(node.getValue()) != 0){
				if (current.getValue().compareTo(node.getValue()) < 0){
					current = current.getLeft();
					level++;
					
				}
				else {
					current = current.getLeft();
					level++;
				}
		}
		
		if (current == null){
			return 0;
		}
		else {
			return level; 
		}
	}


	/** This method asks for user input and gets the name of the state and deletes the node in the binary
	 * tree that has the same name as that state and keeps asking until the user clicks q for quit.
	 *
	 */
	public void delete() {
		TreeNode<State> stateNode = bTree.getRoot();
		String name = Prompt.getString("Enter state name to delete (Q to quit)");
		for (int i = 0; i < name.length(); i++){
			if (name.charAt(i) == ' '){
				name = name.substring(0, i) + "_" + name.substring(i+1, name.length());
			}
		}
		if (name.equals("Q")){
			return; 
		}
		else {
			while(stateNode != null && !stateNode.getValue().getName().equalsIgnoreCase(name)){
				if (stateNode.getValue().getName().compareToIgnoreCase(name) < 0){
					stateNode = stateNode.getRight();
				}
				else {
					stateNode = stateNode.getLeft();
				}
			}
			if (stateNode == null){
				System.out.println(name + " not found");

			}
			else {
				bTree.remove(bTree.getRoot(), stateNode.getValue());
				System.out.println(stateNode.getValue().getName() + " has been deleted!!");
			}
		}
		delete();
	}
	
}
