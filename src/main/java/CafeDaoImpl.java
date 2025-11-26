import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class CafeDaoImpl implements CafeDao {

    @Override
    public void insert(Cafe cafe) {
        String sql = "INSERT INTO coffees (COF_NAME,SUP_ID,PRICE,SALES,TOTAL) VALUES (?,?,?,?,?)";

        try (
                Connection conn = BancoDadosTreino.getConnection();
        PreparedStatement st = conn.prepareStatement(sql)
        ){
            st.setString(1, cafe.getName());
            st.setInt(2, cafe.getId());
            st.setDouble(3, cafe.getPrice());
            st.setInt(4, cafe.getSales());
            st.setInt(5,cafe.getTotal());
            st.executeUpdate();

            if(st.executeUpdate()>0){
                System.out.println("Cafe inserido com sucesso!");
            } else {
                System.out.println("Erro ao inserir Cafe!");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Cafe> findAll() {
        String sql = "SELECT * FROM coffees";
        List<Cafe> cafes = new ArrayList<>();
        try (Connection conn = BancoDadosTreino.getConnection();
        PreparedStatement st = conn.prepareStatement(sql);
        ResultSet rs = st.executeQuery()){
            while (rs.next()) {
                Cafe cafe = new Cafe();
                cafe.setName(rs.getString("COF_NAME"));
                cafe.setId(rs.getInt("SUP_ID"));
                cafe.setPrice(rs.getDouble("PRICE"));
                cafe.setSales(rs.getInt("SALES"));
                cafe.setTotal(rs.getInt("TOTAL"));
                cafes.add(cafe);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return cafes;

    }

    @Override
    public Cafe findById(int id) {
        String sql = "SELECT * FROM coffees WHERE SUP_ID = ?";
        Cafe cafe = new Cafe();
        try (
                Connection conn = BancoDadosTreino.getConnection();
        PreparedStatement st = conn.prepareStatement(sql)
        ) {
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();

            if(rs.next()) {
                cafe.setName(rs.getString("COF_NAME"));
                cafe.setId(rs.getInt("SUP_ID"));
                cafe.setPrice(rs.getDouble("PRICE"));
                cafe.setSales(rs.getInt("SALES"));
                cafe.setTotal(rs.getInt("TOTAL"));
            }
            rs.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return cafe;
    }

    @Override
    public void update(Cafe cafe) {
        //TODO add code
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM coffees WHERE SUP_ID = ?";

        try (
                Connection conn = BancoDadosTreino.getConnection();
                PreparedStatement st = conn.prepareStatement(sql);
        ) {
            st.setInt(1, id);
            st.executeUpdate();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
