package ru.netology.service;

import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;

public class CashbackHackServiceTest {

    @Test
    void shouldCalcRemainBelow1000() {
        CashbackHackService remain = new CashbackHackService();

        int actual = remain.remain(990);
        int expected = 10;

        assertEquals(actual, expected);
    }

    @Test
    void shouldCalcRemainAbove1000() {

        CashbackHackService remain = new CashbackHackService();
        int actual = remain.remain(1010);
        int expected = 990;

        assertEquals(actual, expected);
    }

    @Test
    void shouldCalcRemainEquals1000() {

        CashbackHackService remain = new CashbackHackService();
        int actual = remain.remain(1000);
        int expected = 0;

        assertEquals(actual, expected);
    }

}