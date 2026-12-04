import java.util.Scanner;
public class Q10 {
    public static void main(String[] args){
        Scanner Sc = new Scanner(System.in);
        int n = Sc.nextInt();
        int first = (n/100);
        int last = (n%10);
        System.out.println(first+last);
    }
    
}
