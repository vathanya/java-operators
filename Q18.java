import java.util.Scanner;
public class Q18 {
    public static void main(String[] args){
        Scanner Sc = new Scanner(System.in);
        int a = Sc.nextInt();
        String result = (a>0) ? "Positive" :
                        (a<0) ? "Negative" : "Zero";
        System.out.println(result);
    }
    
}
