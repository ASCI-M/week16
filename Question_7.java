public class Question_7
{
    public static void main(String[] args){
        String str="9876392712";
        boolean s=isValidPhone(str);
        System.out.println("Is the number valid : "+s);
    }
    public static boolean isValidPhone(String phone){
        boolean s = phone.matches("9[78]\\d{8}");
        return s;
    }
}