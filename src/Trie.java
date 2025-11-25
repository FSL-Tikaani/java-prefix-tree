public class Trie {
    private final TrieNode root = new TrieNode();

    // Вставка слова
    public void insert(String word) {
        if (word == null) {
            throw new IllegalArgumentException("insert(): word cannot be null");
        }
        if (word.isEmpty()) {
            throw new IllegalArgumentException("insert(): word cannot be empty");
        }

        TrieNode node = root;

        for (char c : word.toCharArray()) {
            if (c < 'a' || c > 'z') {
                throw new IllegalArgumentException(
                        "insert(): invalid character"
                );
            }

            TrieNode next;
            try {
                next = node.getChild(c);
            } catch (Exception exception) {
                throw new RuntimeException("Error while searching child node", exception);
            }

            if (next == null) {
                next = node.addChild(c);
            }

            node = next;
        }

        node.isEndOfWord = true;
    }

    // Проверка наличия слова
    public boolean contains(String word) {
        if (word == null || word.isEmpty()) {
            return false;
        }

        TrieNode node;
        try {
            node = followPrefix(word);
        } catch (Exception exception) {
            System.err.println("Error in contains(): " + exception.getMessage());
            return false;
        }

        return node != null && node.isEndOfWord;
    }

    // Проверка наличия префикса
    public boolean startsWith(String prefix) {
        if (prefix == null || prefix.isEmpty()) {
            return false;
        }
        try {
            return followPrefix(prefix) != null;
        } catch (Exception exception) {
            System.err.println("Error in startsWith(): " + exception.getMessage());
            return false;
        }
    }

    // Общая функция прохода по префиксу
    private TrieNode followPrefix(String prefix) {
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }

        TrieNode node = root;

        for (char c : prefix.toCharArray()) {
            try {
                node = node.getChild(c);
            } catch (Exception e) {
                throw new RuntimeException("followPrefix() failed on char: " + c, e);
            }

            if (node == null) {
                return null;
            }
        }

        return node;
    }

    // Получение всех слов по префиксу
    public CustomList<String> getByPrefix(String prefix) {
        if (prefix == null) {
            throw new IllegalArgumentException("Prefix cannot be null");
        }

        CustomList<String> result = new CustomList<>();

        TrieNode node;
        try {
            node = followPrefix(prefix);
        } catch (Exception exception) {
            System.err.println("Error in getByPrefix(): " + exception.getMessage());
            return result;
        }

        if (node == null) {
            return result;
        }

        try {
            dfs(node, new StringBuilder(prefix), result);
        } catch (Exception exception) {
            System.err.println("Error dfs(): " + exception.getMessage());
        }

        return result;
    }

    // DFS обход
    private void dfs(TrieNode node, StringBuilder path, CustomList<String> result) {
        if (node == null || path == null || result == null) {
            throw new IllegalArgumentException("Error dfs(): parameters cannot be null");
        }

        if (node.isEndOfWord) {
            result.add(path.toString());
        }

        for (int i = 0; i < node.edges.getSize(); i++) {
            TrieNode.Edge e;
            try {
                e = node.edges.get(i);
            } catch (Exception exception) {
                System.err.println("DFS error: cannot access edge index " + i);
                continue;
            }

            if (e == null) continue;

            path.append(e.ch);
            dfs(e.to, path, result);
            path.deleteCharAt(path.length() - 1);
        }
    }
}
