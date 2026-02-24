public class Question_4
{
    public static void main(String[] args){
        String str = " mOdit saNYASI ";
        String trimmedStr = str.trim();
        String[] split = trimmedStr.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(int i = 0 ; i<split.length ; i++){
            String first = split[i].substring(0,1).toUpperCase();
            String rest = split[i].substring(1).toLowerCase();
            sb.append(first).append(rest).append(" ");         
        }
        System.out.println(sb.toString().trim());
        
        
    }
}