public class RadixSort_Guibone {
    public static void radixSort(int[] arr){
        int max=arr[0];
        for(int n:arr) if(n>max) max=n;
        for(int exp=1; max/exp>0; exp*=10)
            countingSort(arr,exp);
    }
    private static void countingSort(int[] arr,int exp){
        int n=arr.length;
        int[] out=new int[n];
        int[] count=new int[10];
        for(int i=0;i<n;i++) count[(arr[i]/exp)%10]++;
        for(int i=1;i<10;i++) count[i]+=count[i-1];
        for(int i=n-1;i>=0;i--){
            int idx=(arr[i]/exp)%10;
            out[count[idx]-1]=arr[i];
            count[idx]--;
        }
        for(int i=0;i<n;i++) arr[i]=out[i];
    }
    public static void main(String[] args){
        int[] arr={170,45,75,90,802,24,2,66};
        radixSort(arr);
        for(int n:arr) System.out.print(n+" ");
    }
}
