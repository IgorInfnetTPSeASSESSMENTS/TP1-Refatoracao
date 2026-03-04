package com.gildedrose;
/**
 * Implementação responsável pelo item lendário "Sulfuras".
 *
 * Refatoração realizada:
 * No sistema original, a lógica deste item estava misturada com outras
 * regras dentro do metodo updateQuality().
 *
 * O item Sulfuras é um item lendário e possui comportamento especial:
 *  - Sua qualidade nunca muda
 *  - Seu sellIn nunca é alterado
 *
 * Esta classe isola essa regra específica, garantindo que o comportamento
 * do item permaneça consistente e fácil de entender.
 */
public class SulfurasUpdater implements ItemUpdater {

    @Override
    public void update(Item item) {
        // Item lendário, não muda
    }

}
