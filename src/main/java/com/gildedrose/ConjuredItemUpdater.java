package com.gildedrose;
/**
 * Implementação responsável pelos itens "Conjured".
 *
 * Refatoração realizada:
 * Este tipo de item não existia no código original do kata e foi adicionado
 * como parte da evolução do sistema.
 *
 * Itens conjurados possuem a seguinte regra:
 *  - A qualidade diminui duas vezes mais rápido que itens normais
 *  - Após a data de venda, a degradação continua sendo acelerada
 *
 * A implementação foi adicionada sem modificar os outros updaters,
 * demonstrando que a estrutura atual facilita a extensão do sistema.
 */
public class ConjuredItemUpdater implements ItemUpdater {

    private final QualityPolicy quality;

    public ConjuredItemUpdater(QualityPolicy quality) {
        this.quality = quality;
    }

    @Override
    public void update(Item item) {

        quality.decrease(item, 2);

        item.sellIn--;

        if (item.sellIn < 0) {
            quality.decrease(item, 2);
        }

    }
}
