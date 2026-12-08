public class Student {
    final private int id ;
    private String name;
    private double mathGrade, scienceGrade;
    private static int StudentCount=0 ;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

public Student(int id, String name) {
        this(id, name, 0.0, 0.0);
    }

   public Student(int id ,String name ,double mathGrade,double scienceGrade){
        this.name=name;
        this.id=id;
        this.mathGrade=mathGrade;
        this.scienceGrade=scienceGrade;
        StudentCount++;
   }

    public  double getmathGrade() {
        return mathGrade;
    }

    public   double getscienceGrade() {
        return scienceGrade;
    }

    public void setMathGrade(double mathGrade) {
        if(mathGrade>=0||mathGrade<=100){
            this.mathGrade = mathGrade;
        }
        else {
            System.out.println("Invalid grade !");
            this.mathGrade=mathGrade;
        }
    }

    public void setScienceGrade(double scienceGrade) {
        if(scienceGrade>=0||scienceGrade<=100){
            this.scienceGrade = scienceGrade;
        }
        else {
            System.out.println("Invalid grade !");
            this.scienceGrade=scienceGrade;
        }
    }

    public static int getStudentCount() {
        return StudentCount;
    }

    public double getAverage(){
        double average =(scienceGrade+mathGrade )/2.0;
        return average ;
    }
    public  String getStatus(){
        if (getAverage() >=60){
            return ("Pass");


        }
        else{
            return ("Fail");

        }
    }
    public void  displayInfo(){
       System.out.println("name:"+ this.name);
        System.out.println( "ID:" + this.id);
        System.out.println("Science Grade :" + this.scienceGrade);
        System.out.println("Math Grade :"+ this.mathGrade);
        System.out.println("Average is:" +getAverage());
        System.out.println(  " Status is:" +getStatus());


    }
}