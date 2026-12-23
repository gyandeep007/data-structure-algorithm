package com.gyan.datastructure.graph.v3.algorithm;

import com.gyan.datastructure.graph.v3.Graph;
import com.gyan.datastructure.graph.v3.impl.AdjacencyList;
import com.gyan.datastructure.graph.v3.impl.Edge;
import com.gyan.util.Utility;

import java.util.*;

public class DFSTraversal {
  static   int[][] direction = {
            {0,-1},
            {0,+1},
            {-1,0},
            {+1,0}
    };
    public static void dfsPreorder(Graph graph) {
        int n = graph.size();
        boolean[] visited = new boolean[n];
        for (Integer vertex : graph.getVertices()) {
            if (!visited[vertex]) {
                dfsUtilPreorder(graph, vertex, visited);
            }
        }
    }

    private static void dfsUtilPreorder(Graph graph, int source, boolean[] visited) {
        visited[source] = true;
        System.out.print(source + "-->");
        for (Edge current : graph.getNeighbours(source)) {
            if (!visited[current.neighbour]) {
                dfsUtilPreorder(graph, current.neighbour, visited);
            }
        }
    }

    public static void dfsPostOrder(Graph graph) {
        int n = graph.size();
        boolean[] visited = new boolean[n];
        for (Integer vertex : graph.getVertices()) {
            if (!visited[vertex]) {
                dfsUtilPostOrder(graph, vertex, visited);
            }
        }
    }

    private static void dfsUtilPostOrder(Graph graph, int source, boolean[] visited) {
        visited[source] = true;
        for (Edge current : graph.getNeighbours(source)) {
            if (!visited[current.neighbour]) {
                dfsUtilPostOrder(graph, current.neighbour, visited);
            }
        }
        System.out.print(source + "-->");
    }

    //dfs recursive approach
    //preorder
    public static void dfsPreUtil(Graph graph, int source, boolean[] visited, Stack<Integer> stack) {
        visited[source] = true;
        stack.push(source);
        while (!stack.isEmpty()) {
            int current = stack.pop();
            for (Edge neighbour : graph.getNeighbours(current)) {
                if (!visited[neighbour.neighbour]) {
                    visited[neighbour.neighbour] = true;
                    stack.push(neighbour.neighbour);
                }
            }
        }

    }

    //check if given undirected graph is bipartite or not using dfs
    public static boolean solve1(Graph graph, int source, int[] colors) {

        int neighbourColor = colors[source] == 1 ? 2 : 1;
        for (Edge neighbour : graph.getNeighbours(source)) {
            if (colors[neighbour.neighbour] == colors[source]) {
                return false;
            } else if (colors[neighbour.neighbour] == 0) {
                colors[neighbour.neighbour] = neighbourColor;
                solve1(graph, neighbour.neighbour, colors);
            }
        }
        return true;
    }

    public static boolean solve1(Graph graph) {
        int n = graph.size();
        int[] colors = new int[n];
        for (int i = 0; i < n; i++) {
            if (colors[i] == 0) {
                colors[i] = 1;
                if (!DFSTraversal.solve1(graph, i, colors))
                   return false;
            }

        }
        return true;
    }

    //arrival and departure time of vertices in DFS directed acyclic graph
    public static int solve8Util(Graph graph, int source, int time, int[] arrival,
                                  int[] departure, boolean[] visited){
        visited[source] = true;
        arrival[source] = ++time;
        for (Edge neighbour : graph.getNeighbours(source)) {
           if(!visited[neighbour.neighbour]){
              time = solve8Util(graph, neighbour.neighbour, time,arrival,departure,visited);
           }
        }
        departure[source] = ++time;
        return time;
    }

    public static Pair solve8(Graph graph,int source){
        int n = graph.size();
        int[] arrival = new int[n];
        int[] departure = new int[n];
        boolean[] visited = new boolean[n];
         solve8Util(graph,0,0,arrival,departure,visited);
        return new Pair(arrival,departure);
    }

    //find all strongly connected using kosaraju algorithm
    public static List<List<Integer>> solve9(Graph graph){
        int n = graph.size();
        boolean[] visited = new boolean[n];
        Stack<Integer> stack = new Stack<>();
        for (Integer vertex : graph.getVertices()) {
            if(!visited[vertex]){
                doDfs(graph,vertex,visited,stack);
            }
        }
        Arrays.fill(visited,false);
        Graph graph1 = transposeGraph(graph);
        List<List<Integer>> connectedComponentList = new ArrayList<>();
        while (!stack.isEmpty()){
            int current = stack.pop();
            List<Integer> list = new ArrayList<>();
            if(!visited[current]){
                getConnectedComponent(graph1,current,visited,list);
                connectedComponentList.add(list);
            }
        }
        return connectedComponentList;
    }

    private static void getConnectedComponent(Graph graph,int source,boolean[] visited,List<Integer> result){
        visited[source] = true;
        result.add(source);
        for (Edge neighbour : graph.getNeighbours(source)) {
            if(!visited[neighbour.neighbour]){
                getConnectedComponent(graph,neighbour.neighbour,visited,result);
            }
        }
    }

    private static Graph transposeGraph(Graph graph){
        int n = graph.size();
        Graph transposeGraph = new AdjacencyList(n, Graph.GraphType.DIRECTED);
        for (Edge neighbour : graph.getEdges()) {
            transposeGraph.addEdge(neighbour.neighbour,neighbour.vertex);
        }
        return transposeGraph;
    }

    private static void doDfs(Graph graph,int source,boolean[] visited,Stack<Integer> stack){
        visited[source] = true;
        for (Edge neighbour : graph.getNeighbours(source)) {
            if(!visited[neighbour.neighbour]){
                doDfs(graph, neighbour.neighbour, visited,stack);
            }
        }
        stack.push(source);
    }


    //find all strongly connected component using tarjan algorithm
    public static List<List<Integer>> solve10(Graph graph){
        int n = graph.size();
        boolean[] visited = new boolean[n];
        int[] lowlink = new int[n];
        int source=0;
        Stack<Integer> stack = new Stack<>();
        List<List<Integer>> result = new ArrayList<>();
        tarjan(graph,source,0,stack,result,lowlink,visited);
        return result;
    }

    private static void tarjan(Graph graph, int source,int time, Stack<Integer> stack, List<List<Integer>> result,int[] lowlink,boolean[] visited) {

        visited[source] = true;
        stack.push(source);
        lowlink[source] = time++;
        boolean isComponent = true;
        for (Edge neighbour : graph.getNeighbours(source)) {
            if(!visited[neighbour.neighbour]){
                tarjan(graph, neighbour.neighbour, time,stack,result,lowlink,visited);
            }
            if(lowlink[source] > lowlink[neighbour.neighbour]){
                lowlink[source] = lowlink[neighbour.neighbour];
                isComponent = false;
            }
        }
        if(isComponent){
            List<Integer> connectedComponent = new ArrayList<>();
            while (true){
                int current = stack.pop();
                connectedComponent.add(current);
                lowlink[current] = Integer.MAX_VALUE;
                if(current == source)
                    break;
            }
            result.add(connectedComponent);
        }
    }

    static class Pair<S,T>{
        S s;
        T t;

        public Pair(S s,T t){
            this.s = s;
            this.t = t;
        }

       public Pair<S,T> of(){
            return new Pair<>(s,t);
       }

        @Override
        public String toString() {
            return "Pair{" +
                    "s=" + Arrays.toString((int[])(s)) +
                    ", t=" + Arrays.toString((int[])(t)) +
                    '}';
        }
    }

    //print all hamiltonian path
    public static List<List<Integer>> solve11(Graph graph){
        int n = graph.size();
        List<List<Integer>> output = new ArrayList<>();
        for (int i = 0; i <n ; i++) {
            boolean[] visited = new boolean[n];
            visited[i] = true;
            List<Integer> hamiltonianPath = new ArrayList<>();
            hamiltonianPath.add(i);
            hamiltonianPath(graph,i,visited,hamiltonianPath,n,output);
        }
       return output;
    }

    public static void hamiltonianPath(Graph graph,int source,boolean[] visited,List<Integer> path,int n,List<List<Integer>> output){
        if(path.size() == n) {
            output.add(new ArrayList<>(path));
            return;
        }
         for (Edge neighbour : graph.getNeighbours(source)) {
            if(!visited[neighbour.neighbour]){
                visited[neighbour.neighbour] = true;
                path.add(neighbour.neighbour);
                hamiltonianPath(graph, neighbour.neighbour,visited,path,n,output);
                visited[neighbour.neighbour] = false;
                path.remove(path.size()-1);
            }
        }
    }

    //find depth of each node
    public static void findDepth(Graph graph,int curr,int parent,int[] depth,int[] par,boolean[] visited){
        visited[curr] = true;
        par[curr] = parent;
        depth[curr] = depth[parent]+1;
        for (Edge neighbour : graph.getNeighbours(curr)) {
            if(!visited[neighbour.neighbour])
                findDepth(graph,neighbour.neighbour,curr,depth,par,visited);
        }
    }

    //find lca
    public static int lca(Graph graph,int u,int v,int n){
        int[] parent = new int[n];
        int[] depth = new int[n];
        boolean[] visited = new boolean[n];
        findDepth(graph,1,0,depth,parent,visited);

        if(depth[u]<depth[v]){
            int temp = u;
            u = v;
            v=temp;
        }

        int diff = depth[u]-depth[v];
        while (diff>0){
            u=parent[u];
            diff--;
        }
        while (u!=v){
            u=parent[u];
            v=parent[v];
        }
        return u;
    }
    //find all path from source to destination
    public static void findAllPaths(Graph graph,int source,int destination,boolean[] visited,String path,List<String> output){
        if(source == destination){
            output.add(path+destination);
            return;
        }

        path = path+source+"-->";
        visited[source] = true;
        for (Edge neighbour : graph.getNeighbours(source)) {
            if(!visited[neighbour.neighbour])
                findAllPaths(graph, neighbour.neighbour, destination,visited,path,output);
        }
        visited[source] = false;
    }

    public static int minDiceThrow(int[][] grid,int n){
        int[] ds = deltaDiff(grid,n);
        Graph graph = new AdjacencyList(n*n+1, Graph.GraphType.DIRECTED);

        for (int u = 1; u <n*n ; u++) {
            for (int dice = 1; dice <=6 ; dice++) {
                int v = u+dice;
                v+=ds[u];
                if(v<=n*n)
                    graph.addEdge(u,v);
            }
        }

        int[] dist = new int[n*n+1];
        boolean[] visited = new boolean[n*n+1];
        Queue<Integer> queue = new ArrayDeque<>();
        Arrays.fill(dist,Integer.MAX_VALUE);
        dist[1] = 0;
        visited[1] = true;
        queue.add(1);
        while (!queue.isEmpty()){
            int current = queue.poll();
            for (Edge neighbour : graph.getNeighbours(current)) {
                if(!visited[neighbour.neighbour]){
                    visited[neighbour.neighbour] = true;
                    queue.add(neighbour.neighbour);
                    dist[neighbour.neighbour] = dist[current]+1;
                }
            }
        }
        Utility.printArray(dist);
        return dist[n*n];
    }

    public static int[] deltaDiff(int[][] board,int n){
        int[] ds = new int[n*n+1];
        int index = 1;
       // Arrays.fill(ds,1);
        for (int i = n-1; i >=0 ; i--) {
           if(i % 2 ==0){
               for (int j = n-1; j >=0 ; j--) {
                  if(board[i][j] != -1){
                      ds[index] = board[i][j] -index;
                  }
                  index++;
               }
           } else{
               for (int j = 0; j <n ; j++) {
                   if(board[i][j] != -1){
                       ds[index] = board[i][j] -index;
                   }
                   index++;
               }
           }
        }
        return ds;
    }

    public static int maxAreaOfIsland(int[][] grid) {

        int n = grid.length;
        int m = grid[0].length;
        boolean[][] visited = new boolean[n+1][m+1];
        int max = Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(!visited[i][j] ){
                    int temp = solve(grid,i,j,visited);
                    max = Math.max(max,temp);
                }
            }
        }
        return max ;
    }

    public static int solve(int[][] grid,int row,int col,boolean[][] visited){
        visited[row][col] = true;
        if(grid[row][col] == 0)
            return 0;
        int count =1;
        for(int i=0;i<direction.length;i++){
            int newRow = row+direction[i][0];
            int newCol = col+direction[i][1];
            if(isValid(grid,newRow,newCol,visited)  ){
                count+=solve(grid,newRow,newCol,visited);
            }
        }
        return count;
    }

    public static boolean isValid(int[][] grid,int row,int col,boolean[][] visited){
        if(row<0||row>=grid.length||col<0||col>=grid[row].length||visited[row][col]||grid[row][col]==0){
            return false;
        }
        return true;

    }

}
