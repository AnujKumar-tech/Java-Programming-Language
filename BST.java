// //Build a BST

// public class BST {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//         }
//     }
//     public static Node insert( Node root, int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//         }
//         if(root.data > val){
//             //left subtree
//             root.left = insert(root.left, val);
//         }else{
//             root.right = insert(root.right, val);
//         }
//         return root;
//     }
//     public static void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         inorder(root.left);
//         System.out.print(root.data+" ");
//         inorder(root.right);
//     }
//     public static void main(String[] args) {
//         int values[] = {5,1,3,4,2,7};
//         Node root = null;

//         for(int i = 0;i < values.length; i++){
//             root = insert(root,values[i]);
//         }
//         inorder(root);
//     }
// }


//Search in a BST
//Build a BST

// public class BST {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//         }
//     }
//     public static Node insert( Node root, int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//         }
//         if(root.data > val){
//             //left subtree
//             root.left = insert(root.left, val);
//         }else{
//             root.right = insert(root.right, val);
//         }
//         return root;
//     }
//     public static void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         inorder(root.left);
//         System.out.print(root.data+" ");
//         inorder(root.right);
//     }
//     public static boolean search(Node root, int key){
//         if(root == null){
//             return false;
//         }
//         if(root.data == key){
//             return true;
//         }
//         if(root.data > key){
//             return search(root.left, key);
//         }else{
//             return search(root.right, key);
//         }
//     }
//     public static void main(String[] args) {
//         int values[] = {5,1,3,4,2,7};
//         Node root = null;

//         for(int i = 0;i < values.length; i++){
//             root = insert(root,values[i]);
//         }
//         inorder(root);
//         System.out.println();

//         if(search(root, 1)){
//             System.out.println("found");
//         }else{
//             System.out.println("not found");
//         }
//     }
// }


//Delete a Node
// public class BST {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//         }
//     }
//     public static Node insert( Node root, int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//         }
//         if(root.data > val){
//             //left subtree
//             root.left = insert(root.left, val);
//         }else{
//             root.right = insert(root.right, val);
//         }
//         return root;
//     }
//     public static void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         inorder(root.left);
//         System.out.print(root.data+" ");
//         inorder(root.right);
//     }
//     public static Node delete(Node root, int val){
//         if(root.data < val){
//             root.right = delete(root.right,val);
//         }else if(root.data > val){
//             root.left = delete(root.left,val);
//         }
//         else{
//             //case 1 -leaf node
//             if(root.left == null && root.right == null){
//                 return null;
//             }
//             //case 2 - single child
//             if(root.right == null){
//                 return root.left;
//             }
//             //case 3 - both children
//             Node IS = findInorderSuccessor(root.right);
//             root.data = IS.data;
//             root.right = delete(root.right,IS.data);
//         }
//         return root;
//     }
//     public static Node findInorderSuccessor(Node root){
//         while(root.left != null){
//             root = root.left;
//         }
//         return root;
//     }
//     public static void main(String[] args) {
//         int values[] = {8,5,3,1,4,6,10,14};
//         Node root = null;

//         for(int i = 0;i < values.length; i++){
//             root = insert(root,values[i]);
//         }
//         inorder(root);
//         System.out.println();

//         root = delete(root, 10);
//         System.out.println();

//         inorder(root);
//     }
// }


//Print in range
// public class BST {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//         }
//     }
//     public static Node insert( Node root, int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//         }
//         if(root.data > val){
//             //left subtree
//             root.left = insert(root.left, val);
//         }else{
//             root.right = insert(root.right, val);
//         }
//         return root;
//     }
//     public static void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         inorder(root.left);
//         System.out.print(root.data+" ");
//         inorder(root.right);
//     }
//     public static void printInRange(Node root,int k1,int k2){
//         if(root == null){
//             return;
//         }
//         if(root.data >=k1 && root.data <= k2){
//             printInRange(root.left, k1, k2);
//             System.out.print(root.data+" ");
//             printInRange(root.right, k1, k2);
//         }else if(root.data < k1){
//             printInRange(root.left, k1, k2);
//         }else{
//             printInRange(root.right, k1, k2);
//         }
//     }
//     public static void main(String[] args) {
//         int values[] = {8,5,3,1,4,6,10,11,14};
//         Node root = null;

//         for(int i = 0;i < values.length; i++){
//             root = insert(root,values[i]);
//         }
//         inorder(root);
//         System.out.println();

//         printInRange(root, 5, 12);

//     }
// }


//Root to Leaf Path
// import java.util.ArrayList;
// public class BST {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//         }
//     }
//     public static Node insert( Node root, int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//         }
//         if(root.data > val){
//             //left subtree
//             root.left = insert(root.left, val);
//         }else{
//             root.right = insert(root.right, val);
//         }
//         return root;
//     }
//     public static void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         inorder(root.left);
//         System.out.print(root.data+" ");
//         inorder(root.right);
//     }

//     public static void printPath(ArrayList<Integer> path){
//         for(int i=0;i<path.size();i++){
//             System.out.print(path.get(i)+"->");
//         }
//         System.out.println("Null");
//     }
//     public static void printRoot2Leaf(Node root, ArrayList<Integer> path){
//         if(root == null){
//             return;
//         }

//         path.add(root.data);
//         if(root.left == null && root.right == null) {
//             printPath(path);
//         }

//         printRoot2Leaf(root.left, path);
//         printRoot2Leaf(root.right, path);
//         path.remove(path.size() -1);

//     }
//     public static void main(String[] args) {
//         int values[] = {8,5,3,1,4,6,10,11,14};
//         Node root = null;

//         for(int i = 0;i < values.length; i++){
//             root = insert(root,values[i]);
//         }
//         inorder(root);
//         System.out.println();

//         printRoot2Leaf(root, new ArrayList<>());
//     }
// }


///validate BST
// import java.util.ArrayList;
// public class BST {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         Node(int data){
//             this.data = data;
//         }
//     }
//     public static Node insert( Node root, int val){
//         if(root == null){
//             root = new Node(val);
//             return root;
//         }
//         if(root.data > val){
//             //left subtree
//             root.left = insert(root.left, val);
//         }else{
//             root.right = insert(root.right, val);
//         }
//         return root;
//     }
//     public static void inorder(Node root){
//         if(root == null){
//             return;
//         }
//         inorder(root.left);
//         System.out.print(root.data+" ");
//         inorder(root.right);
//     }
//     public static boolean isValidBST(Node root,Node min ,Node max){
//             if(root == null){
//                 return true;
//             }
//             if(min != null && root.data <= min.data){
//                 return false;
//             }
//             else if(max != null && root.data >= max.data){
//                 return false;
//             }
//             return isValidBST(root.left,min,root) && isValidBST(root.right, root, max);
//     }
//     public static void main(String[] args) {
//         int values[] = {8,5,3,1,4,6,10,11,14};
//         Node root = null;

//         for(int i = 0;i < values.length; i++){
//             root = insert(root,values[i]);
//         }
//         inorder(root);
//         System.out.println();

//         if(isValidBST(root, null,null)){
//             System.out.println("valid");
//         }else{
//             System.out.println("not valid");
//         }
//     }
// }


///Mirror a BST
// public class BST {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         public Node (int data){
//             this.data = data;
//             this.left = this.right = null;
//         }    
//     }
//     public static Node createMirror(Node root){ //0(n)
//         if(root == null){
//             return null;
//         }
//         Node leftMirror = createMirror(root.left);
//         Node rightMirror = createMirror(root.right);

//         root.left = rightMirror;
//         root.right = leftMirror;
//         return root;
//     }
//     public static void preorder(Node root){
//         if(root == null){
//             return;
//         }
//         System.out.print(root.data+" ");
//         preorder(root.left);
//         preorder(root.right);
//     }
//     public static void main(String[] args) {
//         Node root = new Node(8);
//         root.left = new Node(5);
//         root.right = new Node(10);
//         root.left.left = new Node(3);
//         root.left.right = new Node(6);
//         root.right.right = new Node(11);

//         root = createMirror(root);
//         preorder(root);
//     }
// }


//Sorted Array to Balanced BST
// public class BST {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         public Node (int data){
//             this.data = data;
//             this.left = this.right = null;
//         }    
//     }

//     public static void preorder(Node root){
//         if(root == null){
//             return;
//         }
//         System.out.print(root.data+" ");
//         preorder(root.left);
//         preorder(root.right);
//     }
//     public static Node createBST(int arr[], int st, int end){
//         if(st > end){
//             return null;
//         }
//         int mid = (st+end)/2;
//         Node root = new Node(arr[mid]);
//         root.left = createBST(arr, st, mid-1);

//         root.right = createBST(arr, mid+1, end);

//         return root;

//     }
//     public static void main(String[] args) {
//         int arr[] = {3,5,6,8,10,11,12};
//         Node root = createBST(arr, 0, arr.length-1);
//         preorder(root);
//     }
// }


///Convert BST to Balanced BST
// import java.util.*;
// public class BST {
//     static class Node {
//         int data;
//         Node left;
//         Node right;

//         public Node (int data){
//             this.data = data;
//             this.left = this.right = null;
//         }    
//     }

//     public static void preorder(Node root){
//         if(root == null){
//             return;
//         }
//         System.out.print(root.data+" ");
//         preorder(root.left);
//         preorder(root.right);
//     }
//     public static void getInorder(Node root, ArrayList<Integer> inorder){
//         if(root == null){
//             return;
//         }
//         getInorder(root.left, inorder);
//         inorder.add(root.data);
//         getInorder(root.right,inorder);
//     }
//     public static Node createBST(ArrayList<Integer> inorder, int st, int end){
//         if(st > end){
//             return null;
//         }
//         int mid = st + (end-st)/2;
//         Node root = new Node(inorder.get(mid));
//         root.left = createBST(inorder, st, mid-1);
//         root.right = createBST(inorder, mid+1, end);

//         return root;
//     }
//     public static Node balanceBST(Node root){  //O(n)
//         //inorder srq
//         ArrayList<Integer> inorder = new ArrayList<>();
//         getInorder(root, inorder);

//         //sorted inorder -> balanced BST
//         root = createBST(inorder, 0,inorder.size()-1);
//         return root;
//     }
//     public static void main(String[] args) {
//         Node root = new Node(8);
//         root.left = new Node(6);
//         root.left.left = new Node(5);
//         root.left.left.left = new Node(3);

//         root.right = new Node(10);
//         root.right.right = new Node(11);
//         root.right.right.right = new Node(12);

//         root = balanceBST(root);
//         preorder(root);
//     }
// }

import org.w3c.dom.Node;

///Size of Largest BST in BT
public class BST {
    static class Node {
        int data;
        Node left;
        Node right;

        public Node (int data){
            this.data = data;
            this.left = this.right = null;
        }    
    }
    static class Info{
        boolean isBST;
        int size;
        int min;
        int max;

        public Info(boolean isBST, int size, int min,int max){
            this.isBST = isBST;
            this.size = size;
            this.min = min;
            this.max = max;
        }
    }
    public static int maxBST = 0;

    public static Info largestBST(Node root){
        if(root == null){
            return new Info(true,0,Integer.MAX_VALUE, Integer.MIN_VALUE);
        }
        Info leftInfo = largestBST(root.left);
        Info rightInfo = largestBST(root.right);
        int size = rightInfo.size + leftInfo.size + 1;
        int min = Math.min(root.data, Math.min(leftInfo.min, rightInfo.min));
        int max = Math.max(root.data, Math.max(leftInfo.max, rightInfo.max));

        if(root.data <= leftInfo.max || root.data >= rightInfo.min){
            return new Info(false, size, min, max);
        }
        if(leftInfo.isBST && rightInfo.isBST){
            maxBST = Math.max(maxBST,size);
            return new Info(true,size,min,max);
        }
        return new Info(false,size,min,max);

    }

    public static void main(String[] args) {
        Node root = new Node(50);
        root.left = new Node(30);
        root.left.left = new Node(5);
        root.left.right = new Node(20);

        root.right = new Node(60);
        root.right.left = new Node(45);
        root.right.right = new Node(70);
        root.right.right.left = new Node(65);
        root.right.right.right = new Node(80);

        Info info = largestBST(root);
        System.out.println("largest BST size = "+maxBST);

    }
}