import java.util.Scanner;
public class Main1{
    public static void main(String[] args){
        float p,n,r,i;
        Scanner sc = new Scanner(System.in);
        System.out.println("principal = ");
        p=sc.nextFloat();
        System.out.println("no of years = ");
        n=sc.nextFloat();
        System.out.println("rate of interest = ");
        r=sc.nextFloat();
        i=p*n*r/100;
        System.out.println("simple interest = "+i);
        System.out.println("hi");
    }
}