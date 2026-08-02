package ru.mentee.power.progress;

public class ProgressTracker {

  public static int calculateTotalProgress(Mentee[] mentees) {
    int index = 0;
    int completedTotal = 0;
    int totalTotal = 0;

    while (index < mentees.length) {
      completedTotal += mentees[index].completedLessons();
      totalTotal += mentees[index].totalLessons();
      index++;
    }

    int remainingTotal = totalTotal - completedTotal;
    System.out.printf("Суммарно: пройдено %d из %d уроков, "
            + "осталось %s уроков",
        completedTotal, totalTotal, remainingTotal);

    return remainingTotal;
  }

  static void main() {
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
    calculateTotalProgress(mentees);
  }

  /**
   * Средний процент прохождения по всем mentee.
   *
   * @throws IllegalArgumentException если массив пуст
   */
  public static double averageProgressPercent(Mentee[] mentees) {
    if (mentees == null || mentees.length == 0) {
      throw new IllegalArgumentException("Пустой список mentee");
    }

    double totalPercent = 0.0;

    for (Mentee mentee : mentees) {
      double percent = mentee.completedLessons() * 100.0 / mentee.totalLessons();
      totalPercent += percent;
    }

    return totalPercent / mentees.length;
  }
}
