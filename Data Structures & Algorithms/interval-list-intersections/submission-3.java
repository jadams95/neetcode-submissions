class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        TreeMap<Integer, Integer> trMap = new TreeMap<>();

        for(int[] f : firstList){
            trMap.put(f[0], trMap.getOrDefault(f[0], 0) + 1);
            trMap.put(f[1] + 1, trMap.getOrDefault(f[1] + 1, 0) - 1);
        }

        for(int[]s : secondList){
            trMap.put(s[0], trMap.getOrDefault(s[0], 0) + 1);
            trMap.put(s[1] + 1, trMap.getOrDefault(s[1] + 1, 0) - 1);
        }

        List<int[]> res = new ArrayList<>();
        int active = 0, prev = 0;
        boolean started = false;

        for(int x: trMap.keySet()){
            if(active == 2){
                res.add(new int[]{prev, x - 1});
            }
            active += trMap.get(x);
            prev = x;
        }
        return res.toArray(new int[res.size()][]);
    }
}