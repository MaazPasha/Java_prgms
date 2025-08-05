public class prg {
    public static void countPrime(int n){
        int factors = 0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
                factors++;
            }
        }
        if(factors==2){
            System.out.println("Prime");
        }else{
            System.out.println("Not Prime");
        }
    }
    public static void print(int n){
        for(int i=1;i<=n;i++){
           
            System.out.println(i);
            countPrime(n);
        }
    }
    class Main{
        public static void main(String[] args)  {
            print(10);
        }}
    }

