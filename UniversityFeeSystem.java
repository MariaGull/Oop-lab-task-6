class UniversityFee{
   String name, regNo;
   int creditHours;
    double ratePerCreditHour;
   UniversityFee(String name,String regNo,int creditHours,double ratePerCreditHour){
       this.name=name;
       this.regNo= regNo;
       this.creditHours=creditHours;
       this.ratePerCreditHour=ratePerCreditHour;
   }
   double calculateFee(){
   return creditHours * ratePerCreditHour;
   }
   void displayDetails(){
       System.out.println("Name: " + name);
       System.out.println("Registration Number: " + regNo);
       System.out.println("Credit Hours: " + creditHours);
   }

}
class UndergraduateFee extends UniversityFee{
    double labFee;
            UndergraduateFee(String name,String regNo,int creditHour, double ratePerCreditHour,double labFee){
                super(name,regNo,creditHour,ratePerCreditHour);
                this.labFee=labFee;
            }
            @Override
    double calculateFee(){
                return super.calculateFee()+labFee;
            }
    @Override
    void displayDetails() {
        super.displayDetails();
        System.out.println("Academic Level: Undergraduate");
    }
}
class MastersFee extends UniversityFee{
    double thesisFee;
    MastersFee(String name,String regNo,int creditHours,double ratePerCreditHour,double thesisFee){
        super(name,regNo,creditHours,ratePerCreditHour);
        this.thesisFee=thesisFee;
    }
    @Override
    double calculateFee(){
        return super.calculateFee()+thesisFee;
    }
    @Override
    void displayDetails(){
        super.displayDetails();
        System.out.println("Academic Level: Masters");
    }
}
class PhDFee extends UniversityFee{
    double researchFee;
    double supervisionFee;
    PhDFee(String name,String regNo,int creditHour,double ratePerCreditHour,double researchFee,double supervisionFee){
        super(name,regNo,creditHour,ratePerCreditHour);
        this.researchFee=researchFee;
        this.supervisionFee=supervisionFee;
    }
    @Override
    double calculateFee(){
       return super.calculateFee()+researchFee+supervisionFee;
    }
    @Override
    void displayDetails(){
        super.displayDetails();
        System.out.println("Academic Level: PhD");
    }
}
public class UniversityFeeSystem {
    public static void main(String [] args ){
        UniversityFee [] students={
            new UndergraduateFee("Maria", "2260058",3,2300.0,1500.0),
            new MastersFee("Asad","23j4095",2,2400,5000.0),
            new PhDFee("Bilal","2395un",2,2500,4500.0,3000.0)
        };
        for (UniversityFee s : students) {
            s.displayDetails();
            System.out.println("Semester Fee: " + s.calculateFee());
            System.out.println("-------------------");
        }
    }
}
