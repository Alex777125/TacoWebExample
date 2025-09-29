package net.paragon.tacoweb;

import lombok.Data;

import java.util.List;

@Data
public class Taco {//сама суть тако
    private String name;
    private List<Ingredient> ingredients; // глупо делать без списка нужных типов {сыр, лепёшка, соус..}

}
