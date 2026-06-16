import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

class GraphBFS {
    private int jumlahNode;
    private List<Integer>[] adj;

    public GraphBFS(int jumlahNode) {
        this.jumlahNode = jumlahNode;
        adj = new ArrayList[jumlahNode];
        for (int i = 0; i < jumlahNode; i++) {
            adj[i] = new ArrayList<>();
        }
    }

    public void addEdge(int v, int w) {
        adj[v].add(w);
        adj[w].add(v);
    }

    public boolean bfsCari(int start, int target, int[] parent) {
        boolean[] visited = new boolean[jumlahNode];
        Queue<Integer> queue = new ArrayDeque<>();

        visited[start] = true;
        queue.add(start);
        parent[start] = -1;

        System.out.println("Mulai dari node: a" + start);

        while (!queue.isEmpty()) {
            int sekarang = queue.remove();
            System.out.println("Dequeue node: a" + sekarang);

            if (sekarang == target) {
                return true;
            }

            for (int tetangga : adj[sekarang]) {
                if (!visited[tetangga]) {
                    visited[tetangga] = true;
                    parent[tetangga] = sekarang;
                    queue.add(tetangga);
                    System.out.println("  Temukan tetangga a" + tetangga + " -> enqueue");
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        GraphBFS graph = new GraphBFS(10); // a0..a9

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 3);
        graph.addEdge(1, 4);
        graph.addEdge(2, 5);
        graph.addEdge(3, 6);
        graph.addEdge(4, 7);
        graph.addEdge(5, 8);
        graph.addEdge(6, 9);

        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka n (0-9) yang ingin dicari (mewakili a0..a9): ");
        int n = input.nextInt();

        int startNode = 0;
        int[] parent = new int[10];

        System.out.println("\n=== PENCARIAN BFS DARI a0 MENCARI a" + n + " ===");
        boolean ditemukan = graph.bfsCari(startNode, n, parent);

        if (ditemukan) {
            System.out.println("\nHASIL: Node a" + n + " ditemukan.");

            List<Integer> path = new java.util.ArrayList<>();
            int current = n;
            while (current != -1) {
                path.add(0, current);
                current = parent[current];
            }

            System.out.print("Jalur BFS: ");
            for (int i = 0; i < path.size(); i++) {
                System.out.print("a" + path.get(i));
                if (i < path.size() - 1) {
                    System.out.print(" -> ");
                }
            }
            System.out.println();
        } else {
            System.out.println("\nHASIL: Node a" + n + " TIDAK ditemukan.");
        }

        input.close();
    }
}