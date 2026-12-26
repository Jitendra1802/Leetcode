class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list= new ArrayList<>();
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int num : bulbs){
            mp.put(num,mp.getOrDefault(num,0)+1);

        }
        for(int num :mp.keySet()){
            if(mp.get(num)%2!=0){
                list.add(num);
            }
        }
        Collections.sort(list);
        return list;
    }
}