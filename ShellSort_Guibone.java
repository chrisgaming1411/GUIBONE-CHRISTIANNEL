public class ShellSort_Guibone {
    public static void shellSort(int[] arr){
        for(int gap=arr.length/2; gap>0; gap/=2){
            for(int i=gap;i<arr.length;i++){
                int temp=arr[i];
                int j=i;
                while(j>=gap && arr[j-gap]>temp){
                    arr[j]=arr[j-gap];
                    j-=gap;
                }
                arr[j]=temp;
            }
        }
    }
    public static void main(String[] args){
        int[] arr={10,4,7,1,3};
        shellSort(arr);
        for(int n:arr) System.out.print(n+" ");
    }
}
