package ru.netology.stats;

public class StatsService {

    // 1. Сумма всех продаж
    public long totalSale(long[] sales) {
        long total = 0;
        for (int i = 0; i < sales.length; i++) {
            total += sales[i];
        }

        return total;
    }

    // 2. Средняя сумма продаж в месяц

    public long averageSale(long[] sales) {
        long average = totalSale(sales) / 12;
        return average;
    }

    // 3. Номер месяца с пиком продаж (последний максимум)

    public int monthMaximumSale(long[] sales) {
        int monthMaximum = 0; // индекс месяца с максимальными продажами
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[monthMaximum]) {
                monthMaximum = i; // запоминаем последний месяц с максимальной продажей
            }
        }
        return monthMaximum + 1;
    }


    // 4. Номер месяца с минимумом продаж (последний минимум)

    public int monthMinimumSale(long[] sales) {
        int monthMinimum = 0; //индекс месяца с минимальными продажами
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[monthMinimum]) {
                monthMinimum = i; // запоминаем последний месяц с минимальной продажей
            }
        }
        return monthMinimum + 1;
    }

// 5. Количество месяцев, где продажи ниже среднего

    public int monthsBelowAverage(long[] sales) {
        long average = averageSale(sales);
        int counter = 0;
        for (long sale : sales) {
            if (sale < average) {
                counter++;
            }

        }
        return counter;
    }
    // 6. Количество месяцев, где продажи выше среднего

    public int monthsAboveAverage(long[] sales) {
        long average = averageSale(sales);
        int counter = 0;
        for (long sale : sales) {
            if (sale > average) {
                counter++;
            }
        }
        return counter;
    }
}

