class Solution {
    public void rotate(int[] arr, int k) {
        int n=arr.length;

        if(n==1){
            return;
        }

        k=k %n;
        int left=0;
        int right = n-1;
        while(left<=right){
            int temp = arr[left];
            arr[left]=arr[right];
            arr[right]=temp;

            left++;
            right--;
        }
        left=0;
        right = k-1;
        while(left<=right){
            int temp = arr[left];
            arr[left]=arr[right];
            arr[right]=temp;

            left++;
            right--;
        }


        left = k;
        right=n-1;
        while(left<=right){
            int temp = arr[left];
            arr[left]=arr[right];
            arr[right]=temp;

            left++;
            right--;
        }

    }
}