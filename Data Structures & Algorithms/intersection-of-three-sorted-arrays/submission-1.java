class Solution {
    public int[] arraysIntersection(int[] arr1, int[] arr2, int[] arr3) {
        int i = 0, j = 0, k = 0;
        List<Integer> res = new ArrayList<>();


        while(i < arr1.length && j < arr2.length && k < arr3.length){
            if(arr1[i] == arr2[j] && arr2[j] == arr3[k]){
                res.add(arr1[i]);
                i++;
                j++;
                k++;
            } else {
                int smallest = Math.min(arr1[i], Math.min(arr2[j], arr3[k]));
                if(arr1[i] == smallest) i++;
                if(arr2[j] == smallest) j++;
                if(arr3[k] == smallest) k++;

            }
            
        }

        return res.stream().mapToInt(Integer::intValue).toArray();
    }
}
