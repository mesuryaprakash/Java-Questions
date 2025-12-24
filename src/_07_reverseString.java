void main() {

    String sample = "python";
    int n = sample.length();

    StringBuilder result = new StringBuilder("");

    for(int i = (n/2) - 1; i >= 0; i--){
        result.append(sample.charAt(i));
    }

    for(int i = n-1; i >= sample.length()/2; i--){
        result.append(sample.charAt(i));
    }

//    int initial = result.charAt(0);
//    result.setCharAt(0, (char) ((initial - 97) + 65));

    result.setCharAt(0, Character.toUpperCase(result.charAt(0)));

    System.out.println(result.toString());
}