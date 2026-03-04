package com.gildedrose;

/**
 * Implementação responsável por atualizar o item "Aged Brie".
 *
 * Refatoração realizada:
 * No código original, a regra de aumento de qualidade do Aged Brie estava
 * misturada em condicionais dentro do metodo updateQuality().
 *
 * Nesta refatoração, a lógica foi isolada nesta classe, garantindo que:
 *  - A qualidade aumenta com o tempo
 *  - Após a data de venda, a qualidade aumenta mais rapidamente
 *  - A qualidade nunca ultrapassa o limite máximo permitido
 *
 * Isso melhora a clareza do código e facilita futuras modificações na regra
 * deste tipo específico de item.
 */

public class AgedBrieUpdater implements ItemUpdater {

    private final QualityPolicy quality;

    public AgedBrieUpdater(QualityPolicy quality) {
        this.quality = quality;
    }

    @Override
    public void update(Item item) {

        quality.increase(item, 1);

        item.sellIn--;

        if (item.sellIn < 0) {
            quality.increase(item, 1);
        }

    }
}
