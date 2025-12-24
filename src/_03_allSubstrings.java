import java.util.Scanner;

Scanner sc = new Scanner(System.in);

void main() {
//    String sample = "abc";
    String sample = sc.nextLine();

    int count = 0;
    List<String> result = new ArrayList<>();

    //n*(n+1)/2
    for(int i = 0; i < sample.length(); i++){
        count = i + 1;
        for(int j = 0; j + count <= sample.length(); j++){
            result.add(sample.substring(j, j+count));
        }
    }

    System.out.println(result);


}