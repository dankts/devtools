package ru.mentee.power.devtools;

import static org.assertj.core.api.Assertions.as;
import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class LiveCodingDemoTest {

  @Test
  void testSumEven() {
    int[] numbers = {1, 4, 5, 6, 9, 10};
    int expected = 20;

    int result = LiveCodingDemo.sumEven(numbers);
    assertThat(result).isEqualTo(expected);
  }

  @Test
  void shouldFindMaxNumber_whenPositiveNumbers() {
    int[] numbers = {1, 4, 5, 6, 9, 10};
    int expected = 10;

    int result = LiveCodingDemo.findMax(numbers);
    assertThat(result).isEqualTo(expected);
  }
}