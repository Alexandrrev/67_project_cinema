package app.domain;

import java.util.Objects;

/*
Этот класс находится на первом слое нашего приложения - домен.
Домен содержит классы, описывающие сущности, с которыми работает приложение.
В нашем случае это Продукт и Покупатель.
 */
public class Ticket {

    private Long id;
    private String title;
    private Genere genere;
    private double price;
    private boolean active;

    public Ticket(String title, double price) {
        this.title = title;
        this.price = price;
        this.genere = genere;
    }

    public void setGenere(Genere genere) {
        this.genere = genere;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Genere getGenere() {
        return genere;
    }

    public Ticket(double numericPrice, String gerne, String title) {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", price=" + price +
                ", active=" + active +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Ticket ticket = (Ticket) o;
        return Double.compare(price, ticket.price) == 0 && active == ticket.active && Objects.equals(id, ticket.id) && Objects.equals(title, ticket.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, price, active);
    }
}
