import java.util.*;
public class Question_3
{
    public static void main(String[] args){
        String str = " abc def ghi jkl mno pqr stu vwx yz ";
        char char_ = str.charAt(7);
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the character you want to check ");
        char char1 = in.next().charAt(0);
        int ind = str.indexOf(char1);
        System.out.println("Char "+char1+" is found initially in position "+ind);
        boolean str2 = str.contains("de");
        System.out.println("Does de exists in String? "+str2);
    }
}