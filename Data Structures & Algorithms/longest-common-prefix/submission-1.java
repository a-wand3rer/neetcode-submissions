class Solution {
    public String longestCommonPrefix(String[] strs) {
        Node root = new Node();

        for (var s : strs) {
            addNode(root, s, 0);
        }

        StringBuilder sb = new StringBuilder();
        Node n = root;
        while (n.childs.size() == 1 && n.endHere == false) {
            sb.append(n.only);
            n = n.childs.get(n.only);
        }

        return sb.toString();
    }

    void addNode(Node n, String s, int idx) {
        var shouldEnd = idx == s.length();
        if (shouldEnd) {
            n.endHere = true;
            return;
        }

        if (!n.childs.containsKey(s.charAt(idx))) {
            var newNode = new Node();
            n.childs.put(s.charAt(idx), newNode);

            if (n.childs.size() == 1) {
                n.only = s.charAt(idx);
            } else {
                n.only = null;
            }

            addNode(newNode, s, idx+1);
        } else {
            addNode(n.childs.get(s.charAt(idx)), s, idx + 1);
        }
    }

    static class Node {
        Map<Character, Node> childs = new HashMap();
        boolean endHere = false;
        Character only = null;
    }
}