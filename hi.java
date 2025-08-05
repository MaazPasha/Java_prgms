import java.util.*;
public class hi {
    public static void largest(int matrix[][]){
        int large=-1;
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]>large){
                    
                    large=matrix[i][j];
                }
            }
        }
        
        System.out.println(large);
    }
    public static boolean search(int matrix[][],int key){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(matrix[i][j]==key){
                    System.out.println("key is at:("+i+","+j+")"+" "+"and key is "+key);
                    return true;
                }
            }
        }
        System.out.println("not found");
        return false;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int matrix[][]=new int[3][3];
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                matrix[i][j]=(int)(Math.random()*10)+1;
            }
        }
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
        largest(matrix);

    }
}
