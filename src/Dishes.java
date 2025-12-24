import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Dishes {

    Scanner sc = new Scanner(System.in);

    void main(){

        ArrayList<Character> dishName = new ArrayList<>();
        HashMap<Character, Integer> dishCount = new HashMap<>();


        while(!sc.hasNextInt()){
            char inp = sc.nextLine().charAt(0);
            dishName.add(inp);
        }

        int n = sc.nextInt();

        for(int i = 0; i < dishName.size(); i++){
//            dishCount[dishName.get(i)]++;
        }
        dishCount.get('A');

        System.out.println(dishName);
        System.out.println(n);
    }
}
