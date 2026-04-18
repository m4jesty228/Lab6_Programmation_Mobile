package com.example.pizzarecipes.dao;

import java.util.List;

/**
 * Interface générique définissant les opérations de base
 * pour la gestion des données (pattern DAO).
 */
public interface IDao<T> {
    T create(T t);
    T update(T t);
    boolean supprimer(long id);
    T rechercherParId(long id);
    List<T> recupererTout();
}