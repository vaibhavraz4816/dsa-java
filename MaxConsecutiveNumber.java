public class MaxConsecutiveNumber {
    public static void main(String[] args) {
        int arr[] = {1,1,0,1,1,1,0,1,1};
        int count = 0;
        int max1 = -1;
        int n = arr.length;
        for(int i = 0;i<n;i++){
            if(arr[i] == 1){
                count++;
            }
            else{
                count = 0;
            }
            max1 = Math.max(max1,count);
        }
        System.out.println("Max Consecutive One is "+max1);
    }
}
