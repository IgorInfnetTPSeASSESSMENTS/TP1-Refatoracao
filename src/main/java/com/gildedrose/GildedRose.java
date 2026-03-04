package com.gildedrose;

import java.util.HashMap;
import java.util.Map;

/**
 * 5 - Avaliação Final de Design
 *
 * 1) A estrutura atual facilita a adição de novos tipos de item? (Princípio Aberto-Fechado - OCP)
 * Sim. A lógica de atualização foi delegada para implementações da interface ItemUpdater.
 * Para adicionar um novo tipo (ex.: "Magic Potion"), basta criar uma nova classe
 * MagicPotionUpdater implementando ItemUpdater e registrar sua associação (nome -> updater),
 * sem precisar alterar as regras internas dos updaters existentes.
 * Dessa forma, o comportamento é estendido por novas classes (extensão) e evita-se modificar
 * código já testado (fechado para modificação), reduzindo risco de regressões.
 *
 * Observação: hoje ainda existe um ponto de variação concentrado no metodo resolveUpdaterFor
 * (seleção do updater por nome). Mesmo assim, a regra de negócio por tipo permanece isolada,
 * e a inclusão de um novo tipo não exige alterar as classes de regras já existentes.
 *
 * 2) Os ItemUpdater respeitam o Princípio da Responsabilidade Única (SRP)?
 * Sim. Cada implementação concreta de ItemUpdater possui uma única responsabilidade:
 * aplicar as regras de atualização de UM tipo específico de item (AgedBrieUpdater, SulfurasUpdater,
 * BackstagePassUpdater, ConjuredItemUpdater, DefaultUpdater). A classe GildedRose, por sua vez,
 * apenas orquestra o processo (iterar itens e delegar para o updater correto), sem misturar regras
 * de negócio de cada item.
 *
 * 3) Existe violação do Princípio da Substituição de Liskov (LSP) nessa hierarquia?
 * Não. Todos os updaters são usados via a interface ItemUpdater e podem ser substituídos entre si
 * sem quebrar o contrato: "update(Item) atualiza o item conforme sua regra".
 * Nenhuma implementação adiciona pré-condições mais fortes (por exemplo, exigir quality em faixa
 * diferente), nem enfraquece pós-condições esperadas (por exemplo, alterar invariantes como quality
 * negativa) em relação ao contrato comum. Além disso, evitamos herança com overrides que mudem
 * comportamento esperado; a hierarquia é composta apenas por interface + classes concretas,
 * o que reduz significativamente risco de violação de LSP.
 */


/**
 * Classe principal responsável por orquestrar a atualização de qualidade dos itens.
 *
 * Refatoração realizada:
 * No código original do Kata GildedRose, toda a lógica de atualização estava concentrada
 * em um único metodo updateQuality() com diversas condicionais aninhadas e lógica duplicada,
 * o que dificultava manutenção, testes e extensão do sistema.
 *
 * Nesta refatoração, aplicamos separação de responsabilidades utilizando o padrão
 * Strategy através da interface ItemUpdater. Cada tipo de item possui uma classe
 * responsável por implementar sua própria lógica de atualização.
 *
 * A classe GildedRose agora possui apenas a responsabilidade de:
 *  - Iterar sobre os itens
 *  - Delegar a atualização ao ItemUpdater apropriado
 *
 * Isso melhora a legibilidade do código e facilita a adição de novos tipos de itens
 * sem modificar as regras existentes.
 */
public class GildedRose {

    private final Item[] items;
    private final Map<String, ItemUpdater> updaters = new HashMap<>();
    private final QualityPolicy quality = new DefaultQualityPolicy();

    public GildedRose(Item[] items) {
        this.items = items;
        registerUpdaters();
    }

    private void registerUpdaters() {

        updaters.put("Aged Brie", new AgedBrieUpdater(quality));
        updaters.put("Sulfuras, Hand of Ragnaros", new SulfurasUpdater());
        updaters.put("Backstage passes to a TAFKAL80ETC concert", new BackstagePassUpdater(quality));

    }

    public void updateQuality() {

        for (Item item : items) {

            ItemUpdater updater = resolveUpdaterFor(item);

            updater.update(item);

        }

    }

    private ItemUpdater resolveUpdaterFor(Item item) {

        if (item == null || item.name == null) {
            return new DefaultUpdater(quality);
        }

        if (item.name.startsWith("Conjured")) {
            return new ConjuredItemUpdater(quality);
        }

        ItemUpdater updater = updaters.get(item.name);

        if (updater == null) {
            return new DefaultUpdater(quality);
        }

        return updater;
    }
}
