
void main() {
    int[] arr = {1,1,1,2,2,3};
    Map<Integer, Integer> mpp = new HashMap<>();
//    Map<Integer, Integer> res = new HashMap<>();

    for(int i = 0; i < arr.length; i++){
        mpp.put(arr[i], mpp.getOrDefault(arr[i],0) + 1);
    }

//    for(int key: mpp.keySet()){
//        res.put(mpp.get(key), key);
//    }

    Set<Integer> res = new HashSet<>();
    for(int freq: mpp.values()){
        if(!res.add(freq)){
            System.out.println("Not Valid");
            return;
        }
    }


    System.out.println("Valid");

}