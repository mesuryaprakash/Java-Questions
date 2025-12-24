import java.util.*;

void main() {

    List<List<Integer>> result = new ArrayList<>();

    String input = "1222311";

    int count = 1;
    for( int i = 1; i < input.length(); i++){
        if(input.charAt(i) == input.charAt(i-1)){
            count++;
        } else {
            result.add(
                    Arrays.asList(
                          count,
                          Character.getNumericValue(input.charAt(i-1))
                    )
            );
            count = 1;
        }
    }

    result.add(
            Arrays.asList(
                    count,
                    Character.getNumericValue(input.charAt(input.length()-1))
            )
    );

    System.out.println(result);



}