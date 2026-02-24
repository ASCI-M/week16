import java.util.*;
public class Question_6
{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        StringBuilder sb = new StringBuilder();
        
        for(int i =str.length()-1 ; i>=0 ; i--){
            sb.append(str.charAt(i));
        }
        System.out.println("Reverse String is "+sb);
        if(sb.toString().equals(str)){
            System.out.println("The string is palindrome");
        }
        else{
            System.out.println("The string is not palindrome");
        }
    }
}