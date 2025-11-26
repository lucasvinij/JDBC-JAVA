import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

public class Cafe implements Serializable {
    private String name;
    private Double price;
    private Integer sales;
    private Integer total;
    private Integer id;

    @Serial
    private static final long serialVersionUID = 1L;

    public Cafe() {}


    public Cafe(String name, Double price, Integer sales, Integer total, Integer id) {
        this.name = name;
        this.price = price;
        this.sales = sales;
        this.total = total;
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cafe cafe = (Cafe) o;
        return Objects.equals(name, cafe.name);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(name);
    }

    public Cafe(String name, Double price, Integer sales, Integer total) {
        this.name = name;
        this.price = price;
        this.sales = sales;
        this.total = total;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getSales() {
        return sales;
    }

    public void setSales(Integer sales) {
        this.sales = sales;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "Cafe{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", sales=" + sales +
                ", total=" + total +
                '}';
    }
}
