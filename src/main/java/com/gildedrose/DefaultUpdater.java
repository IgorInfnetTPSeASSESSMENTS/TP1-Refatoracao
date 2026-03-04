package com.gildedrose;
/**
 * Implementação responsável por atualizar itens comuns.
 *
 * Refatoração realizada:
 * No código original do kata, a lógica de itens comuns estava misturada com
 * diversas outras regras dentro do metodo updateQuality().
 *
 * Esta classe encapsula apenas a lógica de itens padrão, onde:
 *  - A qualidade diminui 1 por dia
 *  - Após a data de venda, a qualidade diminui 2 por dia
 *
 * Essa separação melhora a organização do código e garante que cada tipo de item
 * tenha sua própria regra isolada.
 */
public class DefaultUpdater implements ItemUpdater {

    private final QualityPolicy quality;

    public DefaultUpdater(QualityPolicy quality) {
        this.quality = quality;
    }

    @Override
    public void update(Item item) {

        quality.decrease(item, 1);

        item.sellIn--;

        if (item.sellIn < 0) {
            quality.decrease(item, 1);
        }
    }
}
