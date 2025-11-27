package graph;

public class TestGraphArray {
    public static void main (String[] args) {
        GraphArray myGraph = new GraphArray(5);
        myGraph.addVertex('A');
        myGraph.addVertex('B');
        myGraph.addVertex('C');
        myGraph.addVertex('D');


        myGraph.addEdge('A', 'B', 10);
        myGraph.addEdge('A', 'C', 10);
        myGraph.addEdge('A', 'D', 10);

        myGraph.addEdge('B', 'A', 23);
        myGraph.addEdge('B', 'C', 23);
        myGraph.addEdge('B', 'D', 23);

        myGraph.addEdge('C', 'A', 12);
        myGraph.addEdge('C', 'B', 12);
        myGraph.addEdge('C', 'D', 50);

        myGraph.addEdge('D', 'A', 50);
        myGraph.addEdge('D', 'C', 50);
        myGraph.addEdge('D', 'B', 50);

        System.out.println("*** Matrix ***");
        myGraph.printAdjacencyMatrix();
        myGraph.printVertices();
    }
}
