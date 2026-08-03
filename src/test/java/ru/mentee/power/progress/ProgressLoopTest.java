package ru.mentee.power.progress;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.data.Offset.offset;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProgressLoopTest {

  @Test
  void shouldCalculateTotalProgress_whenMultipleMentees() {
    var mentee1 = new Mentee("Иван", "Москва", "Найти работу", 5, 12);
    var mentee2 = new Mentee("Мария", "Анапа", "Повысить зарплату", 8, 12);
    var mentee3 = new Mentee("Пётр", "Новосибирск", "Стать Senior", 12, 12);
    Mentee[] mentees = {mentee1, mentee2, mentee3};

    int remainingTotal = ProgressTracker.calculateTotalProgress(mentees);

    assertThat(remainingTotal).isEqualTo(11);
    assertThat(mentees).extracting(Mentee::name).containsExactly("Иван", "Мария", "Пётр");
  }

  @Test
  void shouldCalculateTotalProgress_whenAllMenteesCompleted() {
    var mentee1 = new Mentee("Иван", "Москва", "Найти работу", 12, 12);
    var mentee2 = new Mentee("Мария", "Анапа", "Повысить зарплату", 12, 12);
    Mentee[] mentees = {mentee1, mentee2};

    int remainingTotal = ProgressTracker.calculateTotalProgress(mentees);

    assertThat(remainingTotal).isZero();
  }

  @Test
  @DisplayName("Должен выбросить исключение когда completedLessons больше totalLessons")
  void shouldThrowException_whenCompletedGreaterThanTotal() {
    assertThatThrownBy(() -> new Mentee("Иван", "Москва", "Backend", 15, 12))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Некорректные значения прогресса");
  }

  @Test
  @DisplayName("Не должен выбросить исключение когда данные корректны")
  void shouldNotThrowException_whenValidData() {
    assertThatCode(() -> new Mentee("Иван", "Москва", "Backend", 3, 12))
        .doesNotThrowAnyException();
  }

  @Test
  void shouldMainRunWithoutException() {
    assertThatCode(ProgressTracker::main)
        .doesNotThrowAnyException();
  }

  @Test
  void shouldCalculateAverageProgress_whenAllMenteesHaveWholePercents() {
    var mentee1 = new Mentee("Иван",
        "Москва",
        "Найти работу",
        5,
        10);
    var mentee2 = new Mentee("Мария",
        "Анапа",
        "Повысить зарплату",
        6,
        12);
    var mentee3 = new Mentee("Пётр",
        "Новосибирск",
        "Стать Senior",
        7,
        14);

    Mentee[] mentees = {mentee1, mentee2, mentee3};
    double result = ProgressTracker.averageProgressPercent(mentees);

    assertThat(result).isEqualTo(50.0);
  }

  @Test
  void shouldCalculateAverageProgress_whenMenteesHaveFractionalPercents() {
    var mentee1 = new Mentee("Иван",
        "Москва",
        "Найти работу",
        5,
        12);
    var mentee2 = new Mentee("Мария",
        "Анапа",
        "Повысить зарплату",
        8,
        12);
    var mentee3 = new Mentee("Пётр",
        "Новосибирск",
        "Стать Senior",
        12,
        12);

    Mentee[] mentees = {mentee1, mentee2, mentee3};
    double result = ProgressTracker.averageProgressPercent(mentees);

    assertThat(result).isCloseTo(69.44, offset(0.01));
  }

  @Test
  void shouldThrowException_whenMenteesListIsEmpty() {
    Mentee[] mentees = new Mentee[0];
    assertThatThrownBy(() -> ProgressTracker.averageProgressPercent(mentees))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("Пустой список");
  }

  @Test
  void shouldReturnValueInValidRange_whenMenteesHaveProgress() {
    var mentee1 = new Mentee("Иван",
        "Москва",
        "Найти работу",
        12,
        12);
    var mentee2 = new Mentee("Мария",
        "Анапа",
        "Повысить зарплату",
        8,
        12);
    var mentee3 = new Mentee("Пётр",
        "Новосибирск",
        "Стать Senior",
        12,
        12);

    Mentee[] mentees = {mentee1, mentee2, mentee3};
    double result = ProgressTracker.averageProgressPercent(mentees);
    assertThat(result)
        .isGreaterThan(0)
        .isLessThanOrEqualTo(100);
  }
}