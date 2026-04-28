import java.util.*;

class StudentManager{
    final private Map<String,Integer> students = new HashMap<>();

    void addStudents(String name, Integer marks){
        students.put(name,marks);
    }

    int getMark(String name){
        return students.get(name);
    }

    void getHighestMark(){
        if(students.isEmpty()){
            System.out.println("There are No Students in the List");
            return;
        }

        int maxMark = Collections.max(students.values());

        for(Map.Entry<String,Integer> studentData: students.entrySet()){
            if(studentData.getValue() == maxMark){
                System.out.println("Highest Mark getter is " + studentData.getKey() + " has scored " + studentData.getValue());
            }
        }
    }

    public void printSorted() {
        TreeMap<String, Integer> sorted = new TreeMap<>(students);

        for (Map.Entry<String, Integer> entry : sorted.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        manager.addStudents("Abdur Rasheed",99);
        manager.addStudents("Sathish G", 98);
        manager.addStudents("anu",89);

        manager.printSorted();
        manager.getHighestMark();
    }
}