class Solution {
    List<List<Integer>> res=new ArrayList<>();
    List<Integer> curr=new ArrayList<>();

    public List<List<Integer>> combinationSum3(int k, int n) {
        helper(1,k,n);
        return res;
    }

    private void helper(int start, int k, int target){
        if (target==0 && k==0){
            res.add(new ArrayList<>(curr));
            return;
        }

        if (target<0 || k==0){
            return;
        }

        for (int i=start; i<=9; i++){
            curr.add(i);
            helper(i+1, k-1, target-i);
            curr.remove(curr.size()-1);
        }

    }


}