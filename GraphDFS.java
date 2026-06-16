import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class GraphDFS {
    private int jumlahNode;
    private List<Integer>[] adj;

    public GraphDFS(int jumlahNode) {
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

    public boolean dfsCari(int start, int target, boolean[] visited, List<Integer> path) {
        visited[start] = true;
        path.add(start);
        System.out.println("Kunjungi node: a" + start);

        if (start == target) {
            return true;
        }

        for (int tetangga : adj[start]) {
            if (!visited[tetangga]) {
                boolean found = dfsCari(tetangga, target, visited, path);
                if (found) {
                    return true;
                }
            }
        }

        path.remove(path.size() - 1);
        return false;
    }

    public static void main(String[] args) {
        GraphDFS graph = new GraphDFS(10);

        graph.addEdge(0, 1); // a0 - a1
        graph.addEdge(0, 2); // a0 - a2
        graph.addEdge(1, 3); // a1 - a3
        graph.addEdge(1, 4); // a1 - a4
        graph.addEdge(2, 5); // a2 - a5
        graph.addEdge(3, 6); // a3 - a6
        graph.addEdge(4, 7); // a4 - a7
        graph.addEdge(5, 8); // a5 - a8
        graph.addEdge(6, 9); // a6 - a9

        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka n (0-9) yang ingin dicari (mewakili a0..a9): ");
        int n = input.nextInt();

        boolean[] visited = new boolean[10];
        List<Integer> path = new ArrayList<>();

        int startNode = 0;
        System.out.println("\n=== PENCARIAN DFS DARI a0 MENCARI a" + n + " ===");
        boolean ditemukan = graph.dfsCari(startNode, n, visited, path);

        if (ditemukan) {
            System.out.println("\nHASIL: Node a" + n + " ditemukan.");
            System.out.print("Jalur DFS: ");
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