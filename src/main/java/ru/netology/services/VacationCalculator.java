package ru.netology.services;

public class VacationCalculator {
    /*
    Начальный баланс = 0
    income — доход за месяц работы
    expenses — обязательные траты
    threshold — порог для принятия решения об отдыхе
    Если денег >= threshold - отдых
    Если денег < threshold - работа
    */
    public int calculate(int income, int expenses, int threshold) {

        int money = 0; // кол-во денег на счету
        //int month = 0; // счетчик месяцев
        int restMonth = 0; // счетчик месяцев отдыха

        // отдых money >= threshold
        for (int month = 0; month < 12; month++) {
            if (money >= threshold) {
                restMonth++;
                money = money - expenses;
                money = money / 3;
            } else {
                money = money + income;
                money = money - expenses;
            }
        }
        return restMonth;
    }
}

