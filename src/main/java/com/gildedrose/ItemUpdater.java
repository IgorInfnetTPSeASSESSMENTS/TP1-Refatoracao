package com.gildedrose;
/**
 * Interface que define o contrato para atualização de qualidade dos itens.
 *
 * Refatoração realizada:
 * No código original, todas as regras de atualização estavam dentro da classe
 * GildedRose, misturando diferentes responsabilidades.
 *
 * A criação desta interface permite aplicar o padrão Strategy, onde cada tipo
 * de item possui sua própria implementação de atualização.
 *
 * Isso permite que novas regras sejam adicionadas sem alterar a classe principal,
 * seguindo o Princípio Aberto-Fechado (Open/Closed Principle).
 */
public interface ItemUpdater {
    void update(Item item);
}

