package graph;

import java.util.*;

public class GraphArray {
    private final Map<Character, Integer> labelMap;
    private final int numberOfVertices;
    private int curVertex;
    private final int[][] matrix;
    private final List<Character> vertices;

    public GraphArray(int numberOfVertices) {
        if(numberOfVertices > 20) {
            throw new IllegalArgumentException("Too many vertices");
        }
        this.labelMap = new HashMap<>();
        this.vertices = new ArrayList<>();
        this.numberOfVertices = numberOfVertices;
        curVertex = 0;
        this.matrix = new int[numberOfVertices][numberOfVertices];
        for(int i = 0; i < numberOfVertices; i++) {
            for(int j = 0; j < numberOfVertices; j++) {
                matrix[i][j] = -1;
            }
        }
    }
    public void addVertex(char label) {
        if(curVertex >= numberOfVertices) {
            throw new IllegalArgumentException("No space left");
        }
        vertices.add(label);
        labelMap.put(label, curVertex++);
    }
    public void addEdge(char fromLabel, char toLabel, int weight) {
        if(labelMap.containsKey(fromLabel) && labelMap.containsKey(toLabel)) {
            int i = labelMap.get(fromLabel);
            int j = labelMap.get(toLabel);
            matrix[i][j] = weight;
        }else {
            throw new IllegalArgumentException("Connection failed a vertex does not exist");
        }
    }
    // display methods
    public void printAdjacencyMatrix() {
        for(int r = 0; r < curVertex; r++) {
            for(int c = 0; c < curVertex; c++) {
                System.out.print(matrix[r][c] + " ");
            }
            System.out.println();
        }
    }

    // Displays vertex labels with indices.
    public void printVertices() {
        System.out.println("\n*** Graph Vertices ***");
        for(int i = 0; i < curVertex; i++) {
            System.out.println("Vertex " + i + " -> " + vertices.get(i));
        }
    }
}
