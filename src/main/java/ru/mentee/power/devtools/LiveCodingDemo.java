package ru.mentee.power.devtools;

public class LiveCodingDemo {

  static void main() {
    printFizzBuzz(100);
  }

  public static void printFizzBuzz(int n) {
    for (int i = 1; i < n; i++) {
      if (i % 3 == 0 && i % 5 == 0) {
        System.out.println("FizzBuzz");
      } else if (i % 3 == 0) {
        System.out.println("Fizz");
      } else if (i % 5 == 0) {
        System.out.println("Buzz");
      }
    }
  }

  public static int sumEven(int[] numbers) {
    int sum = 0;
    for (int num : numbers) {
      if (num % 2 == 0) {
        sum += num;
      }
    }
    return sum;
  }

  public static int findMax(int[] numbers) {
    if (numbers == null || numbers.length == 0) {
      return Integer.MIN_VALUE;
    }

    int max = numbers[0];
    for (int i = 1; i < numbers.length; i++) {
      if (numbers[i] > max) {
        max = numbers[i];
      }
    }
    return max;
  }
}
