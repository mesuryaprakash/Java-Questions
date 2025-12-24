import java.util.Scanner;

Scanner sc = new Scanner(System.in);

void main() {
    System.out.println("Enter your string...");
    String sample = sc.nextLine();
    String result = "";

    for(int i = 0; i < sample.length(); i++){
        int character = sample.charAt(i);
        if((character >= 65 && character < 65 + 26) || (character >= 97 && character < 97 + 26)){
            result = result + sample.charAt(i);
        }
    }

    System.out.println(result);
}