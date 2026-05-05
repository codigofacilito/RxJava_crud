package com.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;

public class FakeItemDAO implements ItemDAO {

  private final Map<Integer, Item> database = new HashMap<>();
   
    @Override
    public Flowable<List<Item>> getAll() {
           final List<Item> itemList = Arrays.asList(
            new Item(0, "Item 1"),
            new Item(1, "Item 2"),
            new Item(2, "Item 3")
        );
        // Emits the entire list as a single event and completes
        return Flowable.just(itemList);// Simulate network
    }

    @Override
    public Single<Item> getById(int id) {
        return Single.just(database.get(id));
    }

    @Override
    public Completable save(Item item) {
        return Completable.fromAction(() -> database.put(item.getId(), item))
                          .delay(500, TimeUnit.MILLISECONDS);
    }

    @Override
    public Completable update(Item item) {
        return Completable.fromAction(() -> database.put(item.getId(), item))
                          .delay(500, TimeUnit.MILLISECONDS);
    }

    @Override
    public Completable delete(int id) {
        return Completable.fromAction(() -> database.remove(id))
                          .delay(500, TimeUnit.MILLISECONDS);
    }

    @Override
    public Maybe<Item> getUserByAgeMayBe(String id) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}