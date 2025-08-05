public class twiceelement {
    public static boolean twice(int a[]){
        
        // for(int i=0;i<a.length;i++){
        //     for(int j=i+1;j<a.length;j++){
        //         if(a[i]==a[j]){
        //             return true;
        //         }
        //     }
        // }
        // return false;
        int n=a.length;
        for(int i=0;i<n-1;i++){
            if(a[i]==a[i+1]){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        int a[]={1,2,8,2,3};
        System.out.println(twice(a));
    }
}
