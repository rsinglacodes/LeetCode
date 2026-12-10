class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        int n=candidates.length;
        List<List<Integer>> res = new ArrayList<>();
        findcombo(candidates,target,0,new ArrayList<>(),res);

        return res;
                

    }

    void findcombo(int arr[],int target,int index,List<Integer> curr, List<List<Integer>> res){
        if(target==0){
            res.add(new ArrayList<>(curr));
            return ;
        } 
        if(index==arr.length || target<0){
            return ;
        }

        curr.add(arr[index]);
        findcombo(arr,target-arr[index],index,curr,res);

        curr.remove(curr.size()-1);
        findcombo(arr,target,index+1,curr,res);

    }
}