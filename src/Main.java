void main(String[] args) {
    Trie trie = new Trie();

    trie.insert("car");
    trie.insert("cat");
    trie.insert("carrot");
    trie.insert("home");
    trie.insert("hamster");
    trie.insert("batman");

    System.out.println(trie.contains("ca"));
    System.out.println(trie.contains("cat"));
    System.out.println(trie.contains("ha"));
    System.out.println(trie.contains("man"));

    System.out.println(trie.startsWith("ba"));
    System.out.println(trie.startsWith("ho"));
    System.out.println(trie.startsWith("ca"));

    CustomList<String> wordsWithAp = trie.getByPrefix("ca");
    for (int i = 0; i < wordsWithAp.getSize(); i++) {
        System.out.println(wordsWithAp.get(i));
    }

    CustomList<String> wordsWithBa = trie.getByPrefix("ha");
    for (int i = 0; i < wordsWithBa.getSize(); i++) {
        System.out.println(wordsWithBa.get(i));
    }
}
