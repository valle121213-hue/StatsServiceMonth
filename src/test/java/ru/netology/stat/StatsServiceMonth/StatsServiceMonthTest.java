package ru.netology.stat.StatsServiceMonth;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class StatsServiceMonthTest {

    //  Значения массива
    long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};


    // Тест для суммы продаж

    @Test
    public void shouldCalculateSumSales() {
        StatsServiceMonth service = new StatsServiceMonth();

        long expected = 180;
        long actual = service.sumSales(sales);

        Assertions.assertEquals(expected, actual);
    }

    // Тест для среднего занчения продаж
    @Test
    public void shouldCalculateAverageSales() {
        StatsServiceMonth service = new StatsServiceMonth();

        long expected = 15;
        long actual = service.averageSales(sales);

        Assertions.assertEquals(expected, actual);
    }

    // Тпест для
    @Test
    public void shouldFindMaxSalesMonth() {
        StatsServiceMonth service = new StatsServiceMonth();

        int expected = 8;
        int actual = service.maxSalesMonth(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldFindMinSalesMonth() {
        StatsServiceMonth service = new StatsServiceMonth();

        int expected = 9;
        int actual = service.minSalesMonth(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCalculateBelowAverageSales() {
        StatsServiceMonth service = new StatsServiceMonth();

        int expected = 5;
        int actual = service.lowerAverageSales(sales);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCalculateAboveAverageSales() {
        StatsServiceMonth service = new StatsServiceMonth();

        int expected = 5;
        int actual = service.higherAverageSales(sales);

        Assertions.assertEquals(expected, actual);
    }
}

