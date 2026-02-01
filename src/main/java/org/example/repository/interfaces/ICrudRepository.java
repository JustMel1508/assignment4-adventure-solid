package org.example.repository.interfaces;
import java.util.List;
public interface ICrudRepository<T> {
    T create(T entity);
    List<T> getAll();
}