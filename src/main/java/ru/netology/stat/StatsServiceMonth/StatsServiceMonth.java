package ru.netology.stat.StatsServiceMonth;

public class StatsServiceMonth {


    public long sumSales(long[] sales) {
        long sum = 0;
        for (long sale : sales) {

            sum = sum + sale;
        }
        return sum;
    }

    public long averageSales(long[] sales) {
        return sumSales(sales) / sales.length;
    }


    public int maxSalesMonth(long[] sales) {
        int maxManth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxManth]) {
                maxManth = i;
            }
        }
        return maxManth + 1;

    }


    public int minSalesMonth(long[] sales) {

        int minManth = 0;
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minManth]) {
                minManth = i;
            }

        }
        return minManth + 1;
    }

    public int lowerAverageSales(long[] sales) {
        long average = averageSales(sales);
        int quantity = 0;

        for (long sale : sales) {
            if (sale < average) {
                quantity++;
            }
        }
        return quantity;
    }

    public int higherAverageSales(long[] sales) {
        long average = averageSales(sales);
        int quantity = 0;

        for (long sale : sales) {
            if (sale > average) {
                quantity++;
            }
        }
        return quantity;
    }


}





