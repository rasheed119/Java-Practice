import java.util.Arrays;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        int[] num = {1,2,2,3,4,4};
        HashSet remove =new HashSet();

        for(int i=0;i<num.length;i++){
            remove.add(num[i]);
        }
        System.out.println(remove);
    }
}