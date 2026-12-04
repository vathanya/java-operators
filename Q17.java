import java.util.Scanner;
public class Q17 {
    public static void main(String[] args){
        Scanner Sc = new Scanner(System.in);
        int n = Sc.nextInt();
        System.out.println((n > 0 && (n & (n - 1)) == 0)?"Power of Two":"Not a Power of Two");
    }
}
