//inheritance and overriding
class Employee{
    private String name;
    private double baseSalary;

    Employee(String name, double baseSalary){
        this.baseSalary = baseSalary;
        this.name = name;
    }

    public double calculateSalary(){
        return baseSalary;
    }

    public String getName(){
        return name;
    }
}

class FullTimeEmployee extends  Employee{
    FullTimeEmployee(String name, double baseSalary){
        super(name, baseSalary);
    }

    @Override
    public double calculateSalary(){
        return super.calculateSalary();
    }
}

class PartTimeEmployee  extends  Employee{
    private double hourlyRate;
    private double hoursWorked;

    PartTimeEmployee(String name, double baseSalary,double hourlyRate, double hoursWorked ){
        super(name, baseSalary);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary(){
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee extends  Employee{
    private double contractAmount;

    ContractEmployee(String name, double baseSalary,double contractAmount ){
        super(name, baseSalary);
        this.contractAmount = contractAmount;
    }

    @Override
    public double calculateSalary(){
        return contractAmount;
    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee rasheed = new FullTimeEmployee("Abdur Rasheed M", 30000);
        Employee sathish = new PartTimeEmployee("Sathish G",28000, 2000, 8);
        Employee anu = new ContractEmployee("Anukeerthana",25000,15000);

        System.out.println("Salary of " + rasheed.getName() + " is " + rasheed.calculateSalary() );
        System.out.println("Salary of " + sathish.getName() + " is " + sathish.calculateSalary() );
        System.out.println("Salary of " + anu.getName() + " is " + anu.calculateSalary() );
    }
}
