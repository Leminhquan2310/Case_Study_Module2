package repository;

import java.util.List;

public interface IManager<T> {

    void add(T t);

    T update(Long id, T t);

    void delete(Long id);

    List<T> getAll();

    T findOne(Long id);

    int findIndexById(Long id);
}
