class Solution {
    public List<List<Integer>> permute(int[] nums) {
        //M1: Backtracking
        //with for loop only
        
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();

        List<Integer> temp = new ArrayList<>();//Current permutation bana raha hai.Initially, temp = []
        HashSet<Integer> set = new HashSet<>();//Ye batata hai kaunsa number already use ho gaya.

        solve(nums, temp, set, ans, n);//Fir call hoti hai
        return ans;
    }

    static void solve(int[] nums, List<Integer> temp, HashSet<Integer> set, List<List<Integer>> ans, int n)//solve() Sabse pehle temp = [], set = {}
     {
        if (temp.size() == n)//Agar temp = [1,2,3] size = 3 equal hai "n" size se  tho Matlab permutation complete hai. 
        {
            ans.add(new ArrayList<>(temp)); //Copy karke answer mein daal do.
            return; //fir wapas chale jao.
        }

        for (int i = 0; i < n; i++) //Ye har position pe check karega
        {
            if (set.contains(nums[i]))
                continue; // skip if already used

            // STEP 1: do something
            temp.add(nums[i]);
            set.add(nums[i]);

            // STEP 2: explore
            solve(nums, temp, set, ans, n);

            // STEP 3: remove 
            temp.remove(temp.size() - 1);
            set.remove(nums[i]);
        }
    }
}