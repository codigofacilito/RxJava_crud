package com.example;

import java.util.List;

import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.core.Flowable;
import io.reactivex.rxjava3.core.Maybe;
import io.reactivex.rxjava3.core.Single;

public interface ItemDAO {
    Flowable<List<Item>> getAll();
    Single<Item> getById(int id);
    Completable save(Item item);
    Completable update(Item item);
    Completable delete(int id);
    Maybe<Item> getUserByAgeMayBe(String id);
}