import java.util.*;
public class Stdd {
    public static void main(String[] args) {
        Demo d=new Demo(50,"Maaz",new double[]{23.0,56.6,65.7,45.0});
        System.out.println("Average:"+d.calAvg());
        d.checkPF();

    }
}
class Demo{
    int rolln;
    String name;
    double[] marks;
    int sum=0;
    Demo(int rolln,String name,double[] marks){
        this.rolln=rolln;
        this.name=name;
        this.marks=marks;
    }
    double calAvg(){
        Scanner s=new Scanner(System.in);
        rolln=s.nextInt();
        name=s.next();
        for(int i=0;i<marks.length;i++){
            marks[i]=s.nextDouble();
            sum+=marks[i];
        }
        double avg= (double)sum/marks.length;
        return avg;
    }
    void checkPF(){
        if(sum>=25){
            System.out.println("Student is promoted");
        }else{
            System.out.println("Student failed");
        }
    }
}