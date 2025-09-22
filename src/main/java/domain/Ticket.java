package domain;

import java.util.Objects;

public class Ticket {
    private Long id;
    private String titleMovie;
    private Genere gerne;
    private double price;
    private boolean active;

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", titleMovie='" + titleMovie + '\'' +
                ", gerne=" + gerne +
                ", price=" + price +
                ", active=" + active +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Ticket ticket = (Ticket) o;
        return Double.compare(price, ticket.price) == 0 && active == ticket.active && Objects.equals(id, ticket.id) && Objects.equals(titleMovie, ticket.titleMovie) && gerne == ticket.gerne;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, titleMovie, gerne, price, active);
    }
}



