class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequency
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int n = map.size();

        if (n <= k) {
            return 0;
        }

        // Sort entries according to values
        List<Map.Entry<Character, Integer>> list =
            new ArrayList<>(map.entrySet());

        list.sort(Map.Entry.comparingByValue());

        int count = 0;

        // Delete characters with minimum frequency
        for (int i = 0; i < n - k; i++) {
            count += list.get(i).getValue();
        }

        return count;
    }
}