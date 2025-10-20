public class Main {
    void main(String[] args){
        ArrayNumbers arrayNumbers = new ArrayNumbers();
        int[] number1 = {1, 3, 0, 0, 0, 0, 0, 0, 0};
        int[] number2 = {8, 7, 0, 0, 0, 0, 0, 0, 0};
        System.out.println(java.util.Arrays.toString(arrayNumbers.add(number1,number2)));
        int[] number3 = {8, 3 ,0 ,0, 0 ,0 ,0 ,0 ,0};
        int[] number4 = {5, 4 ,0 ,0 ,0, 0, 0 ,0, 0};
        System.out.println(java.util.Arrays.toString(arrayNumbers.subtract(number3,number4)));
        int[] number5 = {2, 3, 6 ,0 ,0, 0, 0 ,0 ,0};
        int number = 2;
        System.out.println(java.util.Arrays.toString(arrayNumbers.multiply(number5, number)));
        int[] number6 = {2, 3, 6 ,0 ,0, 0, 0 ,0 ,0};
        System.out.println(java.util.Arrays.toString(arrayNumbers.divide(number6, number)));
    }

}