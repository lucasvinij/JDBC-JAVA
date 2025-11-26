import java.util.List;

public interface CafeDao {
    void insert(Cafe cafe);
    List<Cafe> findAll();
    Cafe findById(int id);
    void update(Cafe cafe);
    void delete(int id);
}
