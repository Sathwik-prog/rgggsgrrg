import java.util.*;

class gradingsystem {
    public static void main(String[] args) {
        int sum=0;
        String result;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of Subjects: ");
        int noOfSubjects = sc.nextInt();
        int marks[]=new int[noOfSubjects]; //intializing array
        System.out.println("Enter the marks of " +noOfSubjects +" Subjects.Press Enter to give marks for another subject");
        //entering marks
        for(int i=0;i<noOfSubjects;i++){
            marks[i]=sc.nextInt();
        }//calculating sum
        for(int j=0;j<noOfSubjects;j++){
            sum+=marks[j];
        }
        //calculating percentage
        float percentage=(sum/noOfSubjects);
        System.out.println("The percentage is: "+percentage);
        //grading system
        if(percentage>=90){
            result="A+";
        }
        else if(percentage>=80){
            result="A";
        }
        else if(percentage>=70){
            result="B+";
        }
        else if(percentage>=60){
            result="B";
        }
        else if(percentage>=50){
            result="C";
        }
        else{
            result="Fail";
        }
        System.out.println("The Grade is: "+result);
    }
}
