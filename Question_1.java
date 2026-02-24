import java.util.*;
public class Question_1
{
    public static void main(String[]  args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the First String ");
        String s1 = in.nextLine();
        System.out.println("Enter the Second String ");
        String s2 = in.nextLine();
        String s3 = s1.concat(s2);
        System.out.println("Enter the Third String to be compared with concat ");
        String s4 = in.nextLine();
        
        if(s3.equals(s4)){
            System.out.println("Both String are equal");
        }
        else{
             System.out.println("Both String are not  equal");
        }
    }
}