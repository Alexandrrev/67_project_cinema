package app.service;

import app.domain.Genere;
import app.domain.Ticket;
import app.exceptions.TicketNotFoundException;
import app.exceptions.TicketSaveException;
import app.exceptions.TicketUpdateException;
import app.repository.TicketRepository;

import java.util.List;
import java.util.Random;

/*
Этот класс находится на третьем слое нашего приложения - слой сервисов.
Сервисы содержат всю бизнес-логику, то есть логику по всей необходимой
обработке объектов для целей нашего приложения.
Сервис не имеет прямого доступа к базе данных.
Чтобы работать с данными, сервис обращается к репозиторию.
 */
public class TicketService {

    private static TicketService instance;
    private final TicketRepository repository = new TicketRepository();

    private TicketService() {

    }

    public static TicketService getInstance() {
        if (instance == null) {
            instance = new TicketService();
        }
        return instance;
    }

    //    Сохранить продукт в базе данных (при сохранении продукт автоматически считается активным).
    public Ticket save(Ticket ticket) {
        if (ticket == null) {
            throw new TicketSaveException("Продукт не может быть null");
        }

        String title = ticket.getTitle();
        if (title == null || title.trim().isEmpty()) {
            throw new TicketSaveException("Наименование продукта не должно быть пустым");
        }

        if (ticket.getPrice() < 0) {
            throw new TicketSaveException("Цена продукта не должна быть отрицательной");
        }

        ticket.setActive(true);
        return repository.save(ticket);
    }

    //    Вернуть все продукты из базы данных (активные).
    public List<Ticket> getAllActiveTicket() {
        return repository.findAll()
                .stream()
                .filter(Ticket::isActive)
                .toList();
    }

    //    Вернуть один продукт из базы данных по его идентификатору (если он активен).
    public Ticket getActiveProductById(Long id) {
        Ticket ticket = repository.findById(id);

        if (ticket == null || !ticket.isActive()) {
            throw new TicketNotFoundException(id);
        }

        return ticket;
    }

    //    Изменить один продукт в базе данных по его идентификатору.
    public void update(Long id, double newPrice) {
        if (newPrice < 0) {
            throw new TicketUpdateException("Цена продукта не должна быть отрицательной");
        }

        repository.update(id, newPrice);
    }

    //    Удалить продукт из базы данных по его идентификатору.
    public void deleteById(Long id) {
        Ticket ticket = getActiveTicketById(id);
        ticket.setActive(false);
    }

    //    Удалить продукт из базы данных по его наименованию.
    public void deleteByTitle(String title) {
        getAllActiveTicket()
                .stream()
                .filter(x -> x.getTitle().equals(title))
                .forEach(x -> x.setActive(false));
    }

    //    Восстановить удалённый продукт в базе данных по его идентификатору.
    public void restoreById(Long id) {
        Ticket ticket = repository.findById(id);

        if (ticket == null) {
            throw new TicketNotFoundException(id);
        }

        ticket.setActive(true);
    }

    //    Вернуть общее количество продуктов в базе данных (активных).
    public int getActiveTicketCount() {
        return getAllActiveTicket().size();
    }

    //    Вернуть суммарную стоимость всех продуктов в базе данных (активных).
    public double getActiveTicketsTotalCost() {
        // 1 способ. Цикл.
//        double sum = 0.0;
//        for (Ticket ticket : getAllActiveTickets()) {
//            sum += ticket.getPrice();
//        }
//        return sum;

        // 2 способ. Стрим.
        return getAllActiveTicket()
                .stream()
                .mapToDouble(Ticket::getPrice)
                .sum();
    }

    //    Вернуть среднюю стоимость продукта в базе данных (из активных).
    public double getActiveTicketsAveragePrice() {
        // Способ 1. С использованием предыдущих методов.
//        int ticketCount = getActiveTicketsCount();
//
//        if (ticketCount == 0) {
//            return 0.0;
//        }
//
//        return getActiveProductsTotalCost() / productCount;

        // Способ 2. Стрим.
        return getAllActiveTicket()
                .stream()
                .mapToDouble(Ticket::getPrice)
                .average()
                .orElse(0.0);
    }

    public static Ticket getActiveTicketById(long numericId) {
        return null;
    }
    public static Genere generateRandomGenre() {
        Genere[] genres = Genere.values(); // Получаем все значения перечисления
        Random random = new Random();
        return genres[random.nextInt(genres.length)]; // Возвращаем случайный жанр
    }
}
