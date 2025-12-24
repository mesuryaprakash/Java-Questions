void main() {

    List<List<Object>> students = new ArrayList<>();
    students.add(Arrays.asList("Raju", 45));
    students.add(Arrays.asList("Fen", 34));
    students.add(Arrays.asList("reshma", 65));
    students.add(Arrays.asList("Goku", 23));

    int largest = Integer.MIN_VALUE;
    int secondLargest = Integer.MIN_VALUE;

    for(List<Object> student: students){
        int marks = (int) student.get(1);

        if(marks > largest){
            secondLargest = largest;
            largest = marks;

        } else if( marks > secondLargest && marks != largest){
            secondLargest = marks;
        }
    }

    for(List<Object> student: students){
        if((int) student.get(1) == secondLargest){
            System.out.println(student.get(0));
            break;
        }
    }


//    System.out.println(secondLargest);
//    System.out.println(result);



}