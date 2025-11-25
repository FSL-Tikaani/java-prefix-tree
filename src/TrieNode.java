public class TrieNode {

    public static class Edge {
        char ch;
        TrieNode to;

        public Edge(char ch, TrieNode to) {
            if (to == null) {
                throw new IllegalArgumentException("Edge node cannot be null");
            }
            this.ch = ch;
            this.to = to;
        }
    }

    boolean isEndOfWord;
    CustomList<Edge> edges;

    public TrieNode() {
        try {
            edges = new CustomList<>();
        } catch (Exception exception) {
            throw new RuntimeException("Failed to initialize list", exception);
        }
        isEndOfWord = false;
    }

    // Найти ребёнка по символу
    public TrieNode getChild(char c) {
        try {
            for (int i = 0; i < edges.getSize(); i++) {
                Edge e = edges.get(i);
                if (e != null && e.ch == c) {
                    return e.to;
                }
            }
        } catch (IndexOutOfBoundsException exception) {
            System.err.println("Error in getChild: invalid list index");
        } catch (Exception exception) {
            System.err.println("Unexpected error in getChild: " + exception.getMessage());
        }
        return null;
    }

    // Добавить ребро
    public TrieNode addChild(char c) {
        try {
            TrieNode node = new TrieNode();
            edges.add(new Edge(c, node));
            return node;
        } catch (Exception exception) {
            throw new RuntimeException("Failed to add child", exception);
        }
    }
}
