import java.util.Scanner;

Scanner sc = new Scanner(System.in);

void main() {
    System.out.println("Enter your string here...");

    String sample = sc.nextLine();
//    By breaking the string in character
//    char[] sarr = sample.toCharArray();
//    char x = ' ';
//
////    int space = sarr[0];
//    boolean flag = true;
//
//    for(int i = 0; i < sarr.length; i++){
//        int character = sarr[i];
//
//        if(character == 32){
//            flag = true;
//            continue;
//        }
//
//        if(flag){
//            if(!(character > 65 && character < 65 + 26)){
//                character = (character - 97) + 65;
//                x = (char) character;
//                sarr[i] = x;
//            }
//            flag = false;
//        }
//
//    }
//    sample = new String(sarr);
//    System.out.println(sample);

    // By StringBuilder
    StringBuilder s = new StringBuilder(sample);
    boolean flag = true;
    for(int i = 0; i < s.length(); i++){
        int character = s.charAt(i);

        if (character == 32){
            flag = true;
            continue;
        }

        if (flag){
            if(!(character >= 65 && character < 65 + 26)){
                character = (character - 97) + 65;
                char x = (char) character;
                s.setCharAt(i, x);
            }
            flag = false;
        }

    }

    System.out.println(s);


}