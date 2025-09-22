package domain;

import java.util.ArrayList;
import java.util.List;

public class Customer {

    private Long id;
    private String name;
    private boolean active;
    private List<Ticket> cart = new ArrayList<>();

    public void setName(String name) {
        this.name = name;
    }

    public void setId(Long id) {
        this.id = id;
    }

}
