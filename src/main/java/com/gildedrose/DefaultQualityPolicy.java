package com.gildedrose;
/**
 * Implementação da política padrão de controle de qualidade dos itens.
 *
 * Refatoração realizada:
 * No código original, as regras de limite de qualidade estavam duplicadas
 * em diversos trechos dentro do metodo updateQuality().
 *
 * Esta classe centraliza as regras de controle de qualidade, garantindo que:
 *  - A qualidade nunca ultrapasse o valor máximo permitido
 *  - A qualidade nunca fique abaixo de zero
 *
 * Dessa forma evitamos duplicação de código e garantimos consistência
 * no tratamento dos limites de qualidade.
 */
public class DefaultQualityPolicy implements QualityPolicy {

    private static final int MAX_QUALITY = 50;
    private static final int MIN_QUALITY = 0;

    @Override
    public void increase(Item item, int amount) {
        if (item.quality < MAX_QUALITY) {
            item.quality = Math.min(MAX_QUALITY, item.quality + amount);
        }
    }

    @Override
    public void decrease(Item item, int amount) {
        if (item.quality > MIN_QUALITY) {
            item.quality = Math.max(MIN_QUALITY, item.quality - amount);
        }
    }
}
