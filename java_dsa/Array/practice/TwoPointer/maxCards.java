package practice.TwoPointer;

public class maxCards {
    public static int maxCardPoints(int nums[],int k){
        int n=nums.length-1;
        int sum=0;
        //taking first k maxCards
        for(int i=0;i<k;i++){
            sum+=nums[i];
        }
        int maxSum=sum;
        int right=n-1;
        //remove left card adding right card
        for(int left=k-1;left>=0;left--){
            sum-=nums[left];
            sum+=nums[right];
            right--;
            maxSum=Math.max(maxSum,sum);
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int nums[]={1,4,5,6,8,3,4};
        int k=3;
        System.out.println(maxCardPoints(nums, k));
    }
}
