interface Printable{
    void printDetails();
}

interface Exportable{
    void exportToCSV();
}

class Report implements Printable, Exportable{
    @Override
    public void printDetails(){
        System.out.println("This is printable report");
    }

    @Override
    public void exportToCSV(){
        System.out.println("This report is Exportable");
    }
}

class Invoice implements Printable{
    @Override
    public void  printDetails(){
        System.out.println("This is printable invoice");
    }
}


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    private static void printAnything(Printable p) {
        p.printDetails();
    }

    public static void main(String[] args) {
        Report report = new Report();
        Invoice invoice = new Invoice();

        printAnything(report);
        printAnything(invoice);
    }
}