package Scenario_Question;
public class Student
{
   
    private String name;
    private int age;
    private String school;
    private int grade;
    private String citizenship;
    private String phone;
    
    Student(String name, int age, String school, int grade, String citizenship, String phone){
        this.name = name;
        this.age = age;
        this.school = school;
        this.grade = grade;
        this.citizenship = citizenship;
        this.phone = phone;
    }
    
    public String getName(){
        return this.name;
    }
    public int getAge(){
        return this.age;
    }
    public String getSchool(){
        return this.school;
    }
    public int getGrade(){
        return this.grade;
    }
    public String getCitizenship(){
        return this.citizenship;
    }
    public String getPhone(){
        return this.phone;
    }
    
    String getNameInitials(String name){
        StringBuilder initials = new StringBuilder();
        String temp = "";
        String[] split = name.split(" ");
        for(int i=0 ; i<split.length ; i++){
            temp = split[i].charAt(0) + ".";
            initials.append(temp);
        }
        
        return initials.toString();
    }
    @Override
    public String toString(){
        return String.format("%s | %d | Grade %d | %s", name, age, grade, school);
    }
    
    
}