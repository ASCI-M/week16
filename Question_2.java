public class Question_2
{
    public static void main(String[] args){
        String str = " abc def ghi jkl mno pqr stu vwx yz ";
        String str1 =str.trim();
        String subString = str1.substring(0,10);
        String[] split = subString.split("\\s+");//back sequence for space and + for more than 1 space
        System.out.println("Trimmed is " +str1+ " Substring is "+subString); 
        for(String i : split){
            System.out.println(i);
        }
    }
}