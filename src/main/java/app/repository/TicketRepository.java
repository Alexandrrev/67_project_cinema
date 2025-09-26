package app.repository;


import app.domain.Ticket;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/*
Этот класс находится на втором слое нашего приложения - репозитории.
Задача репозитория - осуществлять доступ к данным, которые хранятся в базе данных.
В качестве имитации базы данных у нас в этом классе будет выступать Лист.

Репозитории, как правило, реализуют CRUD-функционал.
CRUD - Create, Read, Update, Delete
 */
public class TicketRepository {

    // Имитация базы данных
    private final List<Ticket> database = new ArrayList<>();

    // Поле, которое учитывает, какой сейчас максимальный ID продукта в базе данных
    private long maxId;

    // Метод, который сохраняет новый продукт в базе данных (Create)
    public Ticket save(Ticket product) {
        product.setId(++maxId);
        database.add(product);
        return product;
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
