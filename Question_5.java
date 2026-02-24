import java.util.*;
public class Question_5
{
    public static void main(String[] args){
        
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the string");
        String str = in.nextLine();
        String str1 = "Hello";
        StringBuilder sb = new StringBuilder(str1);
        sb.append(str);
        int n = 40;
        sb.append(n);
        char c = '!';
        sb.append(c);
        System.out.println(sb.toString());
    }
}