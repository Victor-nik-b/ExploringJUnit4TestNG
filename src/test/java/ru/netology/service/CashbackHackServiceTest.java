package ru.netology.service;

import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CashbackHackServiceTest {

    @Test
    public void shouldCalcRemainBelow1000() {
        CashbackHackService remain = new CashbackHackService();
        int actual = remain.remain(990);
        int expected = 10;

        assertEquals(expected, actual);
    }

    @Test
    public void shouldCalcRemainAbove1000() {

        CashbackHackService remain = new CashbackHackService();
        int actual = remain.remain(1010);
        int expected = 990;

        assertEquals(expected, actual);
    }

    @Test
    public void shouldCalcRemainEquals1000() {

        CashbackHackService remain = new CashbackHackService();
        int actual = remain.remain(1000);
        int expected = 0;

        assertEquals(expected, actual);
    }
}