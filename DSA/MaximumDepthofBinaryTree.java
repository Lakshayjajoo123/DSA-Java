import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class tree{
    int val;
    tree left;
    tree right;
    tree(){}
    tree(int val){
        this.val = val;
    }
    tree(int val,tree left,tree right){
        this.val = val;
        this.left = left;
        this.right = right;
    }
}
public class MaximumDepthofBinaryTree {
    static tree insert(tree root, int val) {
        if (root == null){
            return new tree(val);
        }
        Queue<tree> q = new LinkedList<>();
        q.offer(root);
        while (true){
            tree t = q.poll();
            if (t.left == null){ 
                t.left = new tree(val); 
                break; 
            }
            if (t.right == null){
                t.right = new tree(val); 
                break; 
            }
            q.offer(t.left);
            q.offer(t.right);
        }
        return root;
    }
    public static int MaximumDepthofBinaryTree(tree root){
        if(root==null){
            return 0;
        }
        int left = MaximumDepthofBinaryTree(root.left);
        int right = MaximumDepthofBinaryTree(root.right);
        return 1 + Math.max(left,right);
        
    }
    public static tree invertTree(tree root){
        if(root == null){
            return null;
        }
        tree temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }
    public static void inorderTree(tree root){
        if(root == null){
            return;
        }
        inorderTree(root.left);
        System.out.print(root.val + " ");
        inorderTree(root.right);
    }
    public static boolean isSameTree(tree p,tree q){
        if(p == null && q==null){
            return true;
        }
        else if(p==null || q==null){
            return false;
        }
        else if(p.val != q.val){
            return false;
        }
        return isSameTree(p.left,q.left) && isSameTree(p.right, q.right);
    }
    public static boolean isMirror(tree p,tree q){
        if(p==null && q==null){
            return true;
        }
        else if(p==null || q==null){
            return false;
        }
        else if(p.val != q.val){
            return false;
        }
         return isMirror(p.left,q.right) && isMirror(p.right,q.left);
    }
    public static boolean isSymmetricTree(tree root){
        if(root == null){
            return true;
        }
        tree p = root.left;
        tree q = root.right;
        return isMirror(p,q); 
    }    public static void main(String[] args){
        tree root = null;
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Max depth");
        System.out.println("2.Invert Tree ");
        System.out.println("3. Same Tree");
        System.out.println("4. Symmetric Tree");
        System.out.println("choice");
        int choice = sc.nextInt();
        switch(choice){
            case 1: 
                int n1 = sc.nextInt();
                for(int i=0;i<n1;i++){
                    int val = sc.nextInt();
                    root = insert(root,val);
                }
                System.out.println("Max Depth " + MaximumDepthofBinaryTree(root));
                break;
            case 2:
                int n2 = sc.nextInt();
                for(int i=0;i<n2;i++){
                    int val = sc.nextInt();
                    root = insert(root,val);
                }
                root = invertTree(root);
                System.out.println("Invert Tree : ");
                inorderTree(root);
                break;
            case 3:
                tree p = null;
                System.out.println("ENter n : ");
                int n3 = sc.nextInt();
                System.out.println("Enter p tree elements: ");
                for(int i=0;i<n3;i++){
                    int val = sc.nextInt();
                    p = insert(p,val);
                }
                tree q = null;
                System.out.println("Enter q tree elements: ");
                for(int i=0;i<n3;i++){
                    int val = sc.nextInt();
                    q = insert(q,val);
                }
                System.out.println(isSameTree(p, q));
                break;
            case 4:
                int n4 = sc.nextInt();
                for(int i=0;i<n4;i++){
                    int val = sc.nextInt();
                    root = insert(root,val);
                }
                System.out.println("Is tree Symmetric or not : " + isSymmetricTree(root));
            default:
                break;
        }
        sc.close();
    }
}
