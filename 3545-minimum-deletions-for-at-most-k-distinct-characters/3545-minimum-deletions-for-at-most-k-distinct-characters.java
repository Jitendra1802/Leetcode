class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> mp = new HashMap<>();
        for(char ch : s.toCharArray()){
            mp.put(ch, mp.getOrDefault(ch,0)+1);

        }
        if(mp.size() <= k) {
            return 0;
        }
        ArrayList<Integer> freq = new ArrayList<>(mp.values());

        Collections.sort(freq);

        int del = 0;
        int remove = mp.size() - k;

        for(int i = 0; i < remove; i++) {
            del += freq.get(i);
        }

        return del;
        
    }
}