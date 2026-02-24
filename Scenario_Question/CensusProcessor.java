package Scenario_Question;
import java.util.*;
public class CensusProcessor
{
    String[] csvData = {"Name,Age,School,Grade,Citizenship,Phone",
"Ram Bahadur Thapa,18,Itahari Int. College,12,01-0012345,9841234567",
"Sita Kumari Rai,17,Itahari Int. College,11,01-0054321,9807654321",
"Hari Prasad Sharma,19,ICK College,12,02-0098765,9812345678",
"Gita Devi Tamang,16,ICP College,10,03-0011111,9800000000",
"Bikash Kumar Limbu,18,Itahari Int. College,12,01-0077777,9841111111",
"Anita Rai,17,ICK College,11,04-002222,981234",
"Deepak Shah,20,ICP College,12,01-00ABCDE,9867890123"
};
    public static void main(String[] args){
        CensusProcessor cp = new CensusProcessor();
        Student[] students=parseCSV(cp.csvData);   
        for(Student student : students){
            System.out.println(student);
        }
        String s = generateCensusReport(students);
        System.out.println("\n\n"+s);   
    }
    public static Student[] parseCSV(String[] csvData){
        Student[] students = new Student[csvData.length - 1];//cause header is not being stored;
        for(int i =1 ; i<csvData.length ; i++ ){
            String field = csvData[i];
            String[] splitField = field.split(",");
            String name =splitField[0].trim();
            String school =splitField[2].trim();
            String citizenship =splitField[4].trim();
            String phone =splitField[5].trim();
            int age = Integer.parseInt(splitField[1].trim());
            int grade = Integer.parseInt(splitField[3].trim());
            students[i-1] = new Student(name , age , school ,grade , citizenship , phone);
        
        }   
        return students;
    }
    public static boolean isValidCitizenship(String cit){
        boolean isValid = cit.matches("\\d{2}-\\d{7}");
        return isValid;
        }
    public static int findBySchool(Student[] students, String school){
       int count = 0;
        for(int i = 0; i<students.length ; i++){  
            if(students[i].getSchool().equalsIgnoreCase(school)){
                count++;
            }
        }
        return count;
    }
    public int countByGrade(Student[] students, int grade){
        int count = 0;
        for(int i = 0; i<students.length ; i++){  
            if(students[i].getGrade() == grade){
                count++;
            }
        }
        return count;
    }    
    public static double averageAge(Student[] students){
        double totalAge = 0;
        int totalStudent = 0;
        for(int i = 0; i<students.length ; i++){  
                totalAge += students[i].getAge();
                totalStudent++;
            }
        return totalAge/totalStudent;
    }
    public static String findLongestName(Student[] students){
        int longest = 0;
        for(int i = 0; i<students.length ; i++){  
            if(students[i].getName().length()>students[longest].getName().length()){
                longest = i;
            }
        }
        return students[longest].getName();
    }
    public static String generateCensusReport(Student[] students){
        StringBuilder report = new StringBuilder();
        report.append("==== Nepal School Census Report ===\n");
        int validCiti = 0;
        int totalStd = students.length;
        for(Student s : students){
            if(isValidCitizenship(s.getCitizenship())){
                validCiti++;
            }
        }
        String line1 = String.format("Total Students: %d    Valid Records: %d    Invalid: %d\n",totalStd,validCiti,totalStd-validCiti);
        report.append(line1);
        report.append("----Student List----\n");
        for(int i=0 ; i<students.length ; i++){
            if(isValidCitizenship(students[i].getCitizenship())){
                String initials = students[i].getNameInitials(students[i].getName());
                String line2 = String.format("%s  %s  | %d | GRADE %d | VALID\n",initials,students[i].getName(),students[i].getAge(),students[i].getGrade());
                report.append(line2);
            }
        }
        report.append("...\n");
        for(int i=0 ; i<students.length ; i++){
            if(!isValidCitizenship(students[i].getCitizenship())){
                String initials = students[i].getNameInitials(students[i].getName());
                String line2 = String.format("%s  %s  | %d | GRADE %d | INVALID\n",initials,students[i].getName(),students[i].getAge(),students[i].getGrade());
                report.append(line2);
            }  
        }
        report.append("~ Statistics ~\n");
        String longestName = findLongestName(students);
        String line3 = String.format("Average age: %.2f\nLongest name: %s (%d chars)\nItahari Int. College: %d students",averageAge(students),longestName,longestName.length(),findBySchool(students,"Itahari Int. College"));
        report.append(line3);
        return report.toString();
    }
    
}


