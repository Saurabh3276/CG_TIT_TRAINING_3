public class HonorsAndStanding {
    
    static void standingCalculator(){
        int marks1 = 54, marks2 = 48, marks3 = 61;
        // String honors = "";
        if(marks1<40||marks2<40||marks3 < 40){
            System.out.println("Standing  : Fail");
            return;
        }

        float percentage = (marks1+marks2+marks3)/3;
        float grade      = percentage/10;

        System.out.println("Percentage: "+percentage+"%");
        System.out.println("Score     : "+grade);

        if(grade>=8.5 && marks1>=50 && marks2>=50 && marks3>=50){
            System.out.println("Standing  : First Division With Distinction"); return;
        }

        if(grade>=6){
            System.out.println("Standing  : First Division"); return ;
        }
        
        if(grade >= 4){
            System.out.println("Standing  : Pass"); return;
        }

        if(grade<4){
            System.out.println("Standing  : Fail"); return;
        }

        
    }
    public static void main(String[] args) {
        standingCalculator();
    }
}
