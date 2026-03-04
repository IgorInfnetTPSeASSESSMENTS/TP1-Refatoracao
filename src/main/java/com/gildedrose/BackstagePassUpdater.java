package com.gildedrose;

/**
 * Implementação responsável por atualizar os itens "Backstage passes".
 *
 * Refatoração realizada:
 * No código original, as regras complexas deste item estavam misturadas em
 * várias condicionais dentro do metodo principal.
 *
 * A lógica foi isolada nesta classe para tratar as seguintes regras:
 *  - A qualidade aumenta conforme a data do show se aproxima
 *  - Aumenta mais rapidamente quando faltam 10 dias
 *  - Aumenta ainda mais quando faltam 5 dias
 *  - Após o show, a qualidade cai para 0
 *
 * Essa separação melhora a legibilidade e reduz o acoplamento do sistema.
 */

public class BackstagePassUpdater implements ItemUpdater {

    private final QualityPolicy quality;

    public BackstagePassUpdater(QualityPolicy quality) {
        this.quality = quality;
    }

    @Override
    public void update(Item item) {

        quality.increase(item, 1);

        if (item.sellIn <= 10) {
            quality.increase(item, 1);
        }

        if (item.sellIn <= 5) {
            quality.increase(item, 1);
        }

        item.sellIn--;

        if (item.sellIn < 0) {
            item.quality = 0;
        }

    }
}
