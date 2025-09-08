import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        int c;
        System.out.println("enter the limit of the array");
        Scanner scan = new Scanner(System.in);
        int size = scan.nextInt();
        int []array= new int[size];
        for(int i=0; i<size; i++){
          array[i]=scan.nextInt();
        }
        System.out.println("display array");
         for(int i=0; i<size; i++){
          System.out.println(array[i]);
        }
       int m=size-1;
        while(m>0){
            c=array[m];
            array[m]=array[m-1];
            array[m-1]=c;
            m--;
        }
         System.out.println("display rotated array");
         for(int i=0; i<size; i++){
          System.out.println(array[i]);
        }
    }
}