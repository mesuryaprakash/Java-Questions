void main() {
    String sample = "abccdd";
    Map<Character, Integer> mpp = new HashMap<>();

    int sum = 0;
    for(int i = 0; i < sample.length(); i++){
        mpp.put(sample.charAt(i), mpp.getOrDefault(sample.charAt(i), 0) + 1);
    }

    for(int i : mpp.values()){
        sum += i;
    }

//    System.out.println(sum);
    if(sum % mpp.size() == 0 || (sum - 1) % mpp.size() == 0){
        System.out.println("Valid character frequency");
    } else {
        System.out.println("Not Valid");
    }
}