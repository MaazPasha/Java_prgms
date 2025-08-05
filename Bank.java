class Demo1{
    protected  double balance=0;
    // Demo1(int balance){
    //     this.balance=balance;
    // }
    public Demo1 addAmt(Demo1 d){
         this.balance+=d.balance;
         return this;
        

}
// public double getBal(){
//     return this.balance;
// }
}
public class Bank {
    public static void main(String[] args) {
        Demo1 d=new Demo1();
        d.balance=300;
        Demo1 d1=new Demo1();
        d1.balance=900;
        d.addAmt(d).addAmt(d1);
        System.out.println(d1.balance);
        // System.out.println(d.getBal());
    }
}
