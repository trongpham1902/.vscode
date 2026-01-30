package edu.poly.hello.hello.service;

import java.util.Collection;

import edu.poly.hello.hello.model.java5.Item;

public interface ShoppingCartService {

    Item add(Integer id);

    void remove(Integer id);

    Item update(Integer id, int qty);

    void clear();

    Collection<Item> getItems();

    int getCount();

    double getAmount();
}
