package Dsa_sheet;
import java.util.Arrays;
// brute force

public class merge2Sorted {
    public static int[] mergeSorted(int arr1[],int arr2[]){
       int m=arr1.length;
       int n=arr2.length;
       int merge[]=new int[m+n];

       //copy arr1
       for(int i=0;i<m;i++){
        merge[i]=arr1[i];
       }
       //copy arr2
       for(int i=0;i<n;i++){
        merge[m+i]=arr2[i];
       }
       //combine
       Arrays.sort(merge);

     
       return merge; 
    }
    public static void main(String[] args) {
        int arr1 []={0,2,4,6,8};
        int arr2[]={1,3,5,7};
        int [] result=mergeSorted(arr1, arr2);
        System.out.println(Arrays.toString(result));
    }
}
