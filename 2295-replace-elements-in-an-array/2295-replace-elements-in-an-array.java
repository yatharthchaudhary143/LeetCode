class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> mp=new HashMap<>();

        for (int i=0 ;i<nums.length; i++){
            mp.put(nums[i], i);
        }

        for (int[] x:operations){
            int oldValue=x[0];
            int newValue=x[1];

            int index=mp.get(oldValue);

            mp.remove(oldValue);
            mp.put(newValue, index);

            nums[index]=newValue;
        }

        
        return nums;
    }
}