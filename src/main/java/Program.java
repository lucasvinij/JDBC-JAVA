import java.util.List;

public class Program {
    static void main() {
        CafeDao dao = new CafeDaoImpl();
        List<Cafe> cafes = dao.findAll();
        for (Cafe cafe : cafes) {
            System.out.println(cafe);
        }

    }
}
