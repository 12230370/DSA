import java.util.Scanner;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Graph {
    private LinkedList<Integer> adjacency[];

    public Graph(int b) {
        adjacency = new LinkedList[b];
        for (int i = 0; i < b; i++) {
            adjacency[i] = new LinkedList<Integer>();
        }
    }

    public void insertedge(int s, int d) {
        adjacency[s].add(d);
        adjacency[d].add(s);
        System.out.println(adjacency[d]);
        System.out.println(adjacency[s]);
    }

    public void dfs(int source) {
        boolean visited[] = new boolean[adjacency.length];
        int parent[] = new int[adjacency.length];
        Stack<Integer> q = new Stack<>();
        q.add(source);
        visited[source] = true;
        parent[source] = -1;
        while (!q.isEmpty()) {
            int p = q.pop();
            System.out.println("" + p);
            for (int i = 0; i < adjacency[p].size(); i++) {
                int vertex = adjacency[p].get(i);
                if (!visited[vertex]) {
                    visited[vertex] = true;
                    q.push(vertex);
                    parent[vertex] = p;
                }
            }
        }
    }

    public void bfs(int source) {
        boolean visited[] = new boolean[adjacency.length];
        int parent[] = new int[adjacency.length];
        Queue<Integer> q = new LinkedList<>();
        q.add(source);
        visited[source] = true;
        parent[source] = -1;
        while (!q.isEmpty()) {
            int p = q.poll();
            System.out.println("" + p);
            for (int i = 0; i < adjacency[p].size(); i++) {
                int vertex = adjacency[p].get(i);
                if (!visited[vertex]) {
                    visited[vertex] = true;
                    q.add(vertex);
                    parent[vertex] = p;
                }
            }
        }
    }

    public static void main(String args[]) {
        int v, e, s, d, source;
        Scanner ob = new Scanner(System.in);
        System.out.println("Enter the number of vertices and edges");
        v = ob.nextInt();
        e = ob.nextInt();
        Graph g = new Graph(v);
        System.out.println("Enter The Edges Names");
        for (int i = 0; i < e; i++) {
            s = ob.nextInt();
            d = ob.nextInt();
            g.insertedge(s, d);
        }
        System.out.println("Enter Source For BFS traversal:");
        source = ob.nextInt();
        g.bfs(source);
        g.dfs(source);
    }
}