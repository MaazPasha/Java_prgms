public class selectionsort {
    public static void sortt(int[] a){
        for(int i=0;i<a.length-1;i++){
            int min=Integer.MAX_VALUE;
            for(int j=i+1;j<a.length;j++){
                if(a[j]<min){
                    min=a[j];
                }
            }
            int temp=a[i];
            a[i]=min;
            min=temp;
        }
    }
        public static void printArray(int[] a){
            for(int i=0;i<a.length;i++){
                System.out.print(a[i]+" ");
            }
            System.out.println();
        }
        public static void main(String[] args) {
            int[] a={64,34,25,12,22,11,90};
            sortt(a);
            printArray(a);
        }
    }

