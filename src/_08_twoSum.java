void main() {

    int[] arr = {5,2,2,6,8,11,16};
    Map<Integer, Integer> mpp = new HashMap<>();
    int target = 9;
    boolean flag = false;

    for(int i = 0; i < arr.length; i++){

        int diff = target - arr[i];

        if(mpp.containsKey( diff )){
            System.out.println(mpp.get(diff));
            System.out.println(i);
            flag = true;
            break;
        }

        mpp.put(arr[i], i);
    }

    if(!flag) System.out.println("Not Found");

//    for(int key: mpp.keySet()){
//        if(mpp.containsKey(target - key)) {
//            System.out.println(mpp.get(key));
//            System.out.println(mpp.get(target - key));
//            break;
//        }
//    }

}