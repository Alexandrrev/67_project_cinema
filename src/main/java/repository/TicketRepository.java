package repository;

import domain.Ticket;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TicketRepository {

    private final List<Ticket> database = new ArrayList<>();

    private long maxId;

    // Метод, который сохраняет новый продукт в базе данных (Create)
    public Ticket save(Ticket ticket) {
        ticket.setId(++maxId);
        database.add(ticket);
        return ticket;
    }

    // Метод, который возвращает все продукты из базы данных (Read)
    public List<Ticket> findAll() {
        return database;
    }

    // Метод, который возвращает один конкретный продукт по идентификатору (Read)
    public Ticket findById(Long id) {
        for (Ticket ticket : database) {
            if (ticket.getId().equals(id)) {
                return ticket;
            }
        }
        return null;
    }

    // Метод, который изменяет цену существующего продукта в базе данных (Update)
    public void update(Long id, double newPrice) {
        for (Ticket ticket : database) {
            if (ticket.getId().equals(id)) {
                ticket.setPrice(newPrice);
                break;
            }
        }
    }

    // Метод, который удаляет продукт из базы данных (Delete)
    public void deleteById(Long id) {
        Iterator<Ticket> iterator = database.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getId().equals(id)) {
                iterator.remove();
                break;
            }
        }
    }
}
