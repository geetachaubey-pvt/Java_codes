package developer.company;

public class Q9_Find_the_Largest_Element_in_an_Array {
    public static void main(String[] args) {
        int[] arr = {1,3,5,7,9,10};
        int largest = arr[0];
        for(int num:arr){
            if(num>largest){
                largest = num;
            }
        }
        System.out.println(largest);
    }
}
