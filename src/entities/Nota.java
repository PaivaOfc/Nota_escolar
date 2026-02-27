package entities;

public class Nota {
    public String name;
    public Double gradeOne;
    public Double gradeTwo;
    public Double gradeThree;

    public Double FinalGrade() {
        return (gradeOne + gradeTwo + gradeThree);
    }
    public String ResultGrade() {
        Double Media = 60.00;
        if (FinalGrade() >= Media) {
            return "PASS";
        } else {
            return "FAILED \nMISSING " + String.format("%.2f", (Media - FinalGrade())) + " POINTS";
        }
    }
}
