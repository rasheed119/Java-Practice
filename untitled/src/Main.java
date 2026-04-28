
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

class Developer {
    private String name;
    private double experience;

    public Developer(String name, double experience) {
        this.name = name;
        this.experience = experience;
    }

    public String getName() {
        return name;
    }

    public double getExperience() {
        return experience;
    }
}

public class Main {
    public static void main(String[] args) {
        List<Developer> developer = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Number of Developers");
        final int num = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < num; i++) {
            System.out.println("Enter Developer Name ");
            String name = sc.nextLine();
            System.out.println("Enter Developer Experience (in years)");
            double experience = sc.nextDouble();
            sc.nextLine();
            developer.add(new Developer(name, experience));
        }

        System.out.println("Senoir Developers are ");

        List<Developer> seniorDev = developer.stream().filter(dev -> dev.getExperience() > 3).toList();

        seniorDev.forEach(dev -> System.out.println(dev.getName()));

        int seniorDevCount = seniorDev.size();

        System.out.println("Total Number of Senior Developers: " + seniorDevCount);

        List<String> seniorDevName = seniorDev.stream().map(Developer::getName).collect(Collectors.toList());

        System.out.println(seniorDevName);
        sc.close();
    }
}
