import java.util.*;

public class ArrayNumbers {
    int[] add(int[] number1, int[] number2) {
        int lenght = number1.length;
        int[] result = new int[lenght+1];
        int carry=0;
        for (int i = lenght - 1; i >= 0; i--) {
            int sum = number1[i] + number2[i] + carry;
            result[i + 1] = sum % 10;
            carry = sum / 10;
        }

        if (carry > 0) {
            result[0] = carry;
            return result;
        } else {
            return result;
        }
    }

    int[] subtract(int[] number1, int[] number2) {
        int n = number1.length;
        int[] result = new int[n];
        int borrow = 0;
        for (int i = n - 1; i >= 0; i--) {
            int diff = number1[i] - number2[i] - borrow;
            if (diff < 0) {
                diff += 10;
                borrow = 1;
            } else {
                borrow = 0;
            }
            result[i] = diff;
        }
        int start = 0;
        while (start < n - 1 && result[start] == 0) {
            start++;
        }
        return java.util.Arrays.copyOfRange(result, start, n);
    }

    int[] multiply(int[] numbers, int number){
        int n = numbers.length;
        int[] result = new int[n + 1];
        int carry = 0;
        for (int i = n - 1; i >= 0; i--) {
            int prod = numbers[i] * number + carry;
            result[i + 1] = prod % 10;
            carry = prod / 10;
        }
        result[0] = carry;
        if (carry == 0) {
            return java.util.Arrays.copyOfRange(result, 1, n + 1);
        } else {
            return result;
        }
    }
    int[] divide(int[] numbers, int divisor) {
        int n = numbers.length;
        int[] result = new int[n];
        int remainder = 0;
        for (int i = 0; i < n; i++) {
            int current = remainder * 10 + numbers[i];
            result[i] = current / divisor;
            remainder = current % divisor;
        }
        int start = 0;
        while (start < result.length - 1 && result[start] == 0) {
            start++;
        }
        return Arrays.copyOfRange(result, start, result.length);
    }
}