package Algorithms.LeetCodeHot100.图论;

public class 实现Trie_前缀树 {
    private 实现Trie_前缀树[] children;
    private boolean isEnd;
    public 实现Trie_前缀树() {
        this.children = new 实现Trie_前缀树[26];
        this.isEnd = false;
    }

    public void insert(String word) {
        //获取根节点
        实现Trie_前缀树 root = this;
        //遍历字符串word
        for(char c : word.toCharArray()){
            int index = c - 'a';
            if (root.children[index] == null){
                root.children[index] = new 实现Trie_前缀树();
            }
            root = root.children[index];
        }
        root.isEnd = true;
    }

    public boolean search(String word) {
        //获取根节点
        实现Trie_前缀树 root = this;
        int index = 0;
        //遍历给定的字符串word
        for (char c : word.toCharArray()){
            index = c - 'a';
            if (root.children[index] == null){
                return false;
            }
            root = root.children[index];
        }
        return root.isEnd;
    }

    public boolean startsWith(String prefix) {
        实现Trie_前缀树 root = this;
        for (char c : prefix.toCharArray()){
            int index = c - 'a';
            if (root.children[index] == null){
                return false;
            }
            root = root.children[index];
        }
        return true;
    }
}

