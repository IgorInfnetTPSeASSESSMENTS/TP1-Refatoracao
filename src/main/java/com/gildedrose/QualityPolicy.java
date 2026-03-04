package com.gildedrose;

public interface QualityPolicy {

    void increase(Item item, int amount);

    void decrease(Item item, int amount);

}
