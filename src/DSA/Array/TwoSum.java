package DSA.Array;

class TwoSum {
    public int[] twoSum(int[] nums, int target) {
         HashMap<Integer,Integer> h=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int res=target-nums[i];
            if(h.containsKey(res)){
                return new int[]{h.get(res),i};
            }
            h.put(nums[i],i);
           

        }
         return new int[]{};
    }
}