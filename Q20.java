import java.util.Scanner;
public class Q20 {
    public static void main(String[] args){
        Scanner Sc = new Scanner(System.in);
        int marks = Sc.nextInt();
        System.out.println(marks >= 40 ? "Pass" : "Fail");
        Sc.close();
    }
}

