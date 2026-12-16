package com.gildedrose;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @Test
    void normalItemQualityNeverGoesBelowZero() {
        // given
        Item[] items = new Item[] { new Item("foo", 0, 0) };
        GildedRose app = new GildedRose(items);

        // when
        app.updateQuality();

        // then
        assertEquals(0, app.items[0].quality);
    }

    @ParameterizedTest
    @CsvSource({ "8", "5" })
    void backstagePassQualityIncreasesWhenConcertIsNearButNeverAbove50(int sellIn) {
        // given
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", sellIn, 49) };
        GildedRose app = new GildedRose(items);

        // when
        app.updateQuality();

        // then
        assertEquals(50, app.items[0].quality);
    }

    @ParameterizedTest(name = "sellIn {0}, quality {1} -> {2}")
    @CsvSource({
            "11, 20, 21",   // more than 10 days: +1
            "10, 20, 22",   // 10 days or less: +2
            "6, 20, 22",
            "5, 20, 23",    // 5 days or less: +3
            "1, 20, 23",
            "0, 20, 0"      // after the concert: 0
    })
    void backstagePassQualityChangesAsTheConcertGetsCloser(int sellIn, int quality, int expectedQuality) {
        // given
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", sellIn, quality) };
        GildedRose app = new GildedRose(items);

        // when
        app.updateQuality();

        // then
        assertEquals(expectedQuality, app.items[0].quality);
    }

    @ParameterizedTest(name = "sellIn {0}, quality {1} -> {2}")
    @CsvSource({
            "5, 20, 21",    // before the sell-by date: +1
            "1, 20, 21",    // last day before the sell-by date: +1
            "0, 20, 22",    // sell-by day: sellIn drops below 0, so +2
            "-1, 20, 22",   // after the sell-by date: +2
            "-5, 20, 22",
            "5, 50, 50",    // never above 50
            "-1, 49, 50"
    })
    void agedBrieQualityIncreasesAsItGetsOlderButNeverAbove50(int sellIn, int quality, int expectedQuality) {
        // given
        Item[] items = new Item[] { new Item("Aged Brie", sellIn, quality) };
        GildedRose app = new GildedRose(items);

        // when
        app.updateQuality();

        // then
        assertEquals(expectedQuality, app.items[0].quality);
    }
}
