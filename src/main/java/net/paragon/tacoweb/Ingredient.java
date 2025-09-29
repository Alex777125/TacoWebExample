package net.paragon.tacoweb;

import lombok.Data;

@Data
public class Ingredient { //ингредиенты
    // id Сырная лепёшка Wrap
    private final String id;
    private final String name;
    private final Type type;

    public enum Type {
        WRAP,
        PROTEIN,
        VEGGIES,
        CHEESE,
        SAUCE
    }
}
