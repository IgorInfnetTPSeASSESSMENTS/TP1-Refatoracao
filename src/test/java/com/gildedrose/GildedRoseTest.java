package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GildedRoseTest {

    @Test
    void agedBrieAumentaQualidadeAteMaximo50() {
        Item[] items = { new Item("Aged Brie", 2, 49) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(50, items[0].quality, "Aged Brie deve aumentar até no máximo 50");
    }

    @Test
    void sulfurasNaoSofreAlteracao() {
        Item[] items = { new Item("Sulfuras, Hand of Ragnaros", 0, 80) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(0, items[0].sellIn, "Sulfuras não deve alterar sellIn");
        assertEquals(80, items[0].quality, "Sulfuras não deve alterar quality");
    }

    @Test
    void backstagePassZeraQualidadeAposDataDeVenda() {
        Item[] items = { new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20) };
        GildedRose app = new GildedRose(items);

        app.updateQuality();

        assertEquals(0, items[0].quality, "Backstage pass deve zerar após a data de venda");
    }

    @Test
    void conjuredPerdeQualidadeDuasVezesMaisRapido() {
        Item conjured = new Item("Conjured Mana Cake", 1, 10);
        Item[] items = { conjured };
        GildedRose app = new GildedRose(items);

        app.updateQuality(); // -2
        assertEquals(8, conjured.quality);

        app.updateQuality(); // -4 (2 normal + 2 extra após vencer)
        assertEquals(4, conjured.quality);
    }
}
