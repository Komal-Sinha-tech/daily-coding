package practice.TwoPointer;

public class removeDuplicate {
    public static  int removeDuplicate(int arr[]){
       int i=0;
       for(int j=1;j<arr.length;j++){
        if(arr[i]!=arr[j]){
            i++;
           arr[i]=arr[j];
        }

       }
       return i+1;
    }
    public static void main(String[] args) {
        int arr[]={1,1,1,2,4,4,5};
        int k=removeDuplicate(arr);
        System.out.println("Count"+k);
        for(int i=0;i<k;i++){
            System.out.println(arr[i]+" ");
        }
    }
}
