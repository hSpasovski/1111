package mk.ukim.finki.wp.lab.model;

import lombok.Setter;
import lombok.Getter;

public class Dish {
    @Getter
    private String dishId;
    @Getter
    private String name;
    @Getter
    private String cuisine;
    @Getter
    private int preparationTime;

    public Dish(String dishId, String name, String cuisine, int preparationTime) {
        this.dishId = dishId;
        this.name = name;
        this.cuisine = cuisine;
        this.preparationTime = preparationTime;
    }

}
