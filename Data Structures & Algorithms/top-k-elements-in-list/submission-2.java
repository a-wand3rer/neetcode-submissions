class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Integer> freqs = new HashMap<>();

        for (int i : nums) {
            freqs.compute(i, (_k, v) -> v == null ? 1 : v + 1);
        }

        var entries = freqs.entrySet();
        Node HEAD = null;
        HEAD = buildList(HEAD, entries);

        Node tmp = HEAD;
        for (int i = 0; i < k; i++) {
            result.add(tmp.value);
            tmp = tmp.next;
        }

        return result.stream().mapToInt(Integer::intValue).toArray();
    }

    private Node buildList(Node head, Set<Map.Entry<Integer, Integer>> entries) {
        Node cursor1;
        Node cursor2;

        for (var e : entries) {
            if (head == null) {
                head = new Node(e.getKey(), e.getValue(), null);
                continue;
            }

            if (e.getValue() > head.count) {
                head = new Node(e.getKey(), e.getValue(), head);
                continue;
            }

            cursor1 = head;
            cursor2 = head.next;
            while (cursor2 != null && cursor2.count > e.getValue()) {
                cursor2 = cursor2.next;
                cursor1 = cursor1.next;
            }

            cursor1.next = new Node(e.getKey(), e.getValue(), cursor2);
        }

        return head;
    }

    public static class Node {
        int value;
        int count; // freq
        Node next;

        public Node(int value, int count, Node next) {
            this.value = value;
            this.count = count;
            this.next = next;
        }
    }
}
