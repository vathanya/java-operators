import java.util.Scanner;
public class Q19 {
    public static void main(String[] args){
        Scanner Sc = new Scanner(System.in);
        int a = Sc.nextInt();
        int b = Sc.nextInt();
        int c = Sc.nextInt();
        System.out.println((a>b && a>c) ? a : (b>c) ? b : c);
    }
    
}
