package com.gyan.datastructure.tree.v1.binarytree;

import com.gyan.datastructure.tree.BinaryTree;
import com.gyan.util.Utility;
import org.junit.jupiter.api.Test;

import java.util.*;

class ProblemTest {

    @Test
    void solve1() {
        Node root = createBinaryTree1();
        System.out.println(PostorderTraversal.solve1(root));
    }


    Node createBinaryTree1(){
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        Node node8 = new Node(8);
        node1.left=node2;
        node1.right=node3;
        node2.left=node4;
        node3.right=node5;
        node4.right=node6;
        node5.left=node7;
        node6.left=node8;
       return node1;
    }
    Node createBinaryTree2(){
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(40);
        Node node5 = new Node(50);
        Node node6 = new Node(60);
        node1.left=node2;
        node1.right=node3;
        node2.left=node4;
        node2.right=node5;
        node3.right=node6;
        return node1;
    }

    @Test
    void solve2() {
        Node root = createBinaryTree1();
        int k=5;
       PostorderTraversal.solve2(root,k);
    }

    @Test
    void solve3() {
        Node root  = createBinaryTree1();
        System.out.println(PostorderTraversal.solve3(root));
    }

    @Test
    void solve4() {
        Node root  = createBinaryTree1();
        System.out.println(PostorderTraversal.solve4(root));
    }

    @Test
    void solve5T1() {
        Node root  = createBinaryTree2();
        BFSTraversal.solve5(root);
    }

    @Test
    void solve5T2() {
        Node node1 = new Node(30);
        Node node2 = new Node(50);
        Node node3 = new Node(60);
        Node node4 = new Node(10);
        node1.right=node2;
        node2.left=node3;
        node3.right=node4;
        BFSTraversal.solve5(node1);
    }
    @Test
    void solve5T3() {
        Node node1 = new Node(10);
        Node node2 = new Node(50);
        Node node3 = new Node(60);
        Node node4 = new Node(70);
        Node node5 = new Node(20);
        Node node6 = new Node(80);
        node1.left=node2;
        node1.right=node3;
        node3.left=node4;
        node3.right=node5;
        node4.right=node6;
        BFSTraversal.solve5(node1);
    }

    @Test
    void solve6T1() {
        Node root  = createBinaryTree2();
      //  Problem.maxLevel=0;
        PreorderTraversal.solve6(root,1);
    }
    @Test
    void solve6T2() {
        Node node1 = new Node(30);
        Node node2 = new Node(50);
        Node node3 = new Node(60);
        Node node4 = new Node(10);
        node1.right=node2;
        node2.left=node3;
        node3.right=node4;
     //   Problem.maxLevel=0;
        PreorderTraversal.solve6(node1,1);
    }
    @Test
    void solve6T3() {
        Node node1 = new Node(10);
        Node node2 = new Node(50);
        Node node3 = new Node(60);
        Node node4 = new Node(70);
        Node node5 = new Node(20);
        Node node6 = new Node(8);
        node1.left=node2;
        node1.right=node3;
        node3.left=node4;
        node3.right=node5;
        node4.right=node6;
     //   Problem.maxLevel=0;
        PreorderTraversal.solve6(node1,1);
    }

    @Test
    void solve7() {
        Node node1 = new Node(20);
        Node node2 = new Node(8);
        Node node3 = new Node(12);
        Node node4 = new Node(3);
        Node node5 = new Node(5);
        node1.left = node2;
        node1.right=node3;
        node2.left=node4;
        node2.right=node5;
        System.out.println(PostorderTraversal.solve7(node1));

    }

    @Test
    void solve8() {
        Node node1 = new Node(3);
        Node node2 = new Node(4);
        Node node3 = new Node(8);
        Node node4 = new Node(5);
        Node node5 = new Node(9);
        Node node6 = new Node(7);
        Node node7 = new Node(6);
        Node node8 = new Node(10);
        node1.left=node2;
        node1.right = node3;
        node2.left=node4;
        node2.right = node5;
        node3.right=node6;
        node3.left=node8;
        node6.left=node7;


    }

    @Test
    void solve9() {
        Node node1 = new Node(3);
        Node node2 = new Node(4);
        Node node3 = new Node(8);
        Node node4 = new Node(5);
        Node node5 = new Node(9);
        Node node6 = new Node(7);
        Node node7 = new Node(6);
        Node node8 = new Node(10);
        node1.left=node2;
        node1.right = node3;
        node2.left=node4;
        node2.right = node5;
        node3.right=node6;
        node3.left=node8;
        node6.left=node7;


    }

    @Test
    void solve10() {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(40);
        Node node5 = new Node(50);
        Node node6 = new Node(60);
        Node node7 = new Node(80);
        node1.left =  node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node7;
        node3.left = node5;
        node3.right = node6;
       // node4.left = node7;
        System.out.println(Problem.solve10(node1));
    }

    @Test
    void solve11() {
        Node node1 = new Node(10);
        Node node2 = new Node(5);
        Node node3 = new Node(20);
        Node node4 = new Node(30);
        Node node5 = new Node(35);
        node1.left=node2;
        node1.right=node3;
        node1.right=node3;
        node3.left=node4;
        node3.right=node5;






    }



    @Test
    void solve13() {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(60);
        Node node4 = new Node(30);
        Node node5 = new Node(80);
        Node node6 = new Node(40);
        Node node7 = new Node(50);
        Node node8 = new Node(90);
        Node node9 = new Node(60);
        Node node10 = new Node(18);

        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node5;
        node5.right = node8;
        node4.left = node6;
        node4.right = node7;
        node6.left = node9;
        node8.right = node10;

        System.out.println(PostorderTraversal.solve13(node1));
    }

    @Test
    void solve14() {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(40);
        Node node5 = new Node(50);
        Node node6 = new Node(60);
        Node node7 = new Node(70);
        Node node8 = new Node(80);
        node1.left  = node2;
        node1.right = node3;
        node3.left  = node4;
        node3.right = node5;
        node4.left  = node6;
        node5.left  = node7;
        node5.right = node8;
        System.out.println(Problem.solve14(node1,70,80).data);

    }

    @Test
    void solve15() {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(50);
        Node node4 = new Node(30);
        Node node5 = new Node(40);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right = node5;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        Problem.solve15(node1,0,map);
        System.out.println(map);
    }

    @Test
    void solve16() {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(40);
        Node node5 = new Node(50);
        node1.left = node2;
        node1.right = node3;
        node3.left = node4;
        node3.right = node5;
        TreeMap<Integer, List<Integer>> map = new TreeMap<>();
        Problem.solve16(node1,0,map);
        System.out.println(map);
    }

    @Test
    void solve17() {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(40);
        Node node5 = new Node(50);
        Node node6 = new Node(60);
        Node node7 = new Node(70);
        node1.left = node2;
        node1.right = node3;
        node2.left  = node4;
        node2.right = node5;
        node3.left  = node6;
        node3.right = node7;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        Problem.solve17(node1,0,map);
        System.out.println(map);
    }

    @Test
    void solve18() {
        Node node1 = new Node(10);
        Node node2 = new Node(20);
        Node node3 = new Node(30);
        Node node4 = new Node(40);
        Node node5 = new Node(50);
        Node node6 = new Node(60);
        Node node7 = new Node(70);
        node1.left = node2;
        node1.right = node3;
        node2.left  = node4;
        node2.right = node5;
        node3.left  = node6;
        node3.right = node7;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        Problem.solve18(node1,0,map);
        System.out.println(map);
    }

    @Test
    void testSolve15() {
    }

    @Test
    void solve19() {
        System.out.println(Problem.solve19(5));
        Utility.printArray(Problem.dp);
    }

    @Test
    void countBinaryTree() {
        System.out.println(Problem.countBinaryTree(5));
    }

    @Test
    void solve20() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        Node node8 = new Node(8);
        Node node9 = new Node(9);
        Node node10 = new Node(10);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right=node5;
        node3.left=node6;
        node3.right=node7;
        node4.left=node8;
        node4.right = node9;
        node5.left = node10;
        List<Integer> output = new ArrayList<>();
        Problem.solve20(node1,0,output);
        System.out.println(output);
    }

    @Test
    void invertBinaryTree() {

        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        Node node8 = new Node(8);
        Node node9 = new Node(9);
        node1.left = node2;
        node1.right = node3;
        node2.left = node4;
        node2.right=node5;
        node3.left=node6;
        node3.right=node7;
        node4.left=node8;
        node4.right = node9;

        BFSTraversal.solve3(node1);
        Problem.invertBinaryTree(node1);
        BFSTraversal.solve3(node1);
        Problem.invertBinaryTree(node1);
        BFSTraversal.solve3(node1);
    }

    @Test
    void solve21() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        Node node8 = new Node(8);
        node5.left = node7;
        node5.right = node8;
        node1.left=node2;
        node1.right=node3;
        node2.left=node4;
        node2.right=node5;
        node4.left = node6;
        int[] prevNode = {-1};
        System.out.println(Problem.solve21(node1,2,prevNode));

    }

    @Test
    void maxPathSum() {
        Node node1 = new Node(5);
        Node node2 = new Node(4);
        Node node3 = new Node(8);
        Node node4 = new Node(11);
        Node node5 = new Node(13);
        Node node6 = new Node(4);
        Node node7 = new Node(7);
        Node node8 = new Node(2);
        Node node9 = new Node(1);
        node1.left=node2;
        node1.right = node3;
        node2.left = node4;
        node3.left = node5;
        node3.right = node6;
        node4.left=node7;
        node4.right = node8;
        node6.right=node9;
        int i = Problem.maxPathSum(node1);
        System.out.println(i);
    }


    @Test
    void maxSubarray() {
        List<Object> output = new ArrayList<>();
        output.add("name");
        output.add(30);
        output.add('a');
        System.out.println((int)output.get(1)+60);
    }

    @Test
    void test(){
        for (int i = 1; i <0 ; i++) {
            System.out.println("hello");
        }
    }

    @Test
    void solve22V1() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        Node node8 = new Node(8);
        Node node9 = new Node(9);
        Node node10 = new Node(10);
        Node node11 = new Node(11);
        node1.left=node2;
        node1.right=node3;
        node2.left=node4;
        node4.left=node6;
        node4.right=node7;
        node6.right=node9;
        node9.left=node10;
        node9.right=node11;
        node3.left=node5;
        node5.right=node8;
        List<Integer> result = new ArrayList<>();
        Problem.solve22V1(node1,0,new HashSet<Integer>(),result);
        System.out.println(result);
    }

    @Test
    void solve22V2() {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);
        Node node7 = new Node(7);
        Node node8 = new Node(8);
        Node node9 = new Node(9);
        Node node10 = new Node(10);
        Node node11 = new Node(11);
        node1.left=node2;
        node1.right=node3;
        node2.left=node4;
        node4.left=node6;
        node4.right=node7;
        node6.right=node9;
        node9.left=node10;
        node9.right=node11;
        node3.left=node5;
        node5.right=node8;

        List<Integer> result =  Problem.solve22V2(node1);
        System.out.println(result);
    }
}
