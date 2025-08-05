

public class bubblesort {
    public static void sortt(int[] arr){
        for(int turn=0;turn<arr.length-1;turn++){
            for(int j=arr.length-2;j>=0;j--){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
       
    }
        public static void printArray(int[] arr){
            for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
        public static void main(String[] args) {
            int[] arr = {64,34,25,12,22,11,90};
            sortt(arr);
            printArray(arr);
        }
    }
    

