package management;

import java.util.List;

public interface IManager<T> {

    boolean add(T t);

    boolean update(Long id, T t);

    boolean delete(Long id);

    List<T> getAll();

    T findOne(Long id);

    int findIndexById(Long id);
}
