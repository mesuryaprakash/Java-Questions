void main() {

    int[] arr = {1,8,6,2, 5, 4, 8, 3, 7};
    int n = arr.length;
    int result = Integer.MIN_VALUE;

    int i = 0, j = n-1;
    while(i < j){

        int  l = Integer.min(arr[i], arr[j]);
        int b = j - i;
        result = Integer.max(result, l * b);

        if(arr[i] < arr[j]) i++;
        else j--;
    }

    System.out.println(result);
}