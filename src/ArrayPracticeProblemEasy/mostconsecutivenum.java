package ArrayPracticeProblemEasy;

public class mostconsecutivenum {
    public static int findMaxiConsecutiveOnes(int[] nums){
        int cnt = 0;
        int maxi = 0;
        for (int i=0; i<nums.length; i++) {
            if (nums[i] == 1) {
                cnt++;
            } else {
                cnt = 0;
            }
            maxi = Math.max(maxi, cnt);
        }
        return maxi;

    }
    public static void main(String[] args) {
        int[] nums = {1, 1, 0, 1, 1, 1};
        int ans = findMaxiConsecutiveOnes(nums);
        System.out.println(ans);
    }
}
