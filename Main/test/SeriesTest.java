/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import main.Series;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author dylan
 */


public class SeriesTest {
    Series seriesApp;

    @BeforeEach
    public void setup() {
        seriesApp = new Series();
        seriesApp.CaptureSeries("101", "Extreme Sports", "12", "10");
    }

    @Test
    public void TestSearchSeries() {
        assertTrue(seriesApp.searchSeries("101").contains("Extreme Sports"));
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        assertEquals("Series with Series Id: 999 was not found!", seriesApp.searchSeries("999"));
    }

    @Test
    public void TestUpdateSeries() {
        seriesApp.updateSeries("101", "Extreme Sports 2025", "10", "12");
        assertTrue(seriesApp.searchSeries("101").contains("Extreme Sports 2025"));
    }

    @Test
    public void TestDeleteSeries() {
        assertTrue(seriesApp.deleteSeries("101", true));
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        assertFalse(seriesApp.deleteSeries("999", true));
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(seriesApp.isValidAge("10"));
    }

    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        assertFalse(seriesApp.isValidAge("32"));
    }
}