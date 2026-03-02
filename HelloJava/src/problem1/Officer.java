package problem1;
 public class Officer extends Employee {

     public double FindSalary(double c)
     {
         double s=getExperience()*Math.pow(getScore(),c);
        return s;
     }

}
