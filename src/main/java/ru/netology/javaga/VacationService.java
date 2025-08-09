package ru.netology.javaga;

public class VacationService {
    public int calculate(int income, int expenses, int threshold) {
        int balance = 0;
        int vacationMonths = 0;
        for (int month = 1; month <= 12; month++) {
            if (balance >= threshold) {

                balance -= expenses;
                balance /= 3;
                vacationMonths++;
            } else {

                balance += income;
                balance -= expenses;
            }
        }

        return vacationMonths;
    }
}