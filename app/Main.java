package app;

import graph.Digraph;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import sort.Topological;

public class Main {
    public static void main(String[] args) throws IOException {
        Path input = Path.of(args.length > 0 ? args[0] : "input.txt");
        Path output = Path.of(args.length > 1 ? args[1] : "output.txt");

        try (Scanner scanner = new Scanner(Files.newBufferedReader(input))) {
            int vertices = scanner.nextInt();
            scanner.nextLine();

            String[] courses = new String[vertices];
            for (int v = 0; v < vertices; v++) {
                courses[v] = scanner.nextLine();
            }

            Digraph graph = new Digraph(vertices);
            int edges = scanner.nextInt();
            for (int i = 0; i < edges; i++) {
                graph.addEdge(scanner.nextInt(), scanner.nextInt());
            }

            List<String> result = new ArrayList<>();
            try {
                for (int v : new Topological(graph).order()) {
                    result.add(courses[v]);
                }
            } catch (IllegalArgumentException e) {
                result.add(e.getMessage());
            }

            Files.write(output, result);
        }
    }
}
