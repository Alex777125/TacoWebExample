package net.paragon.tacoweb.web;


import lombok.extern.slf4j.Slf4j;
import net.paragon.tacoweb.Ingredient;
import net.paragon.tacoweb.Taco;
import net.paragon.tacoweb.TacoOrder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Controller
@RequestMapping("/design")
@SessionAttributes("tacoOrder") // зачем? Что такое сеанс?
//Объект TacoOrder, упомянутый выше в аннотации @Session
//Attributes, хранит состояние собираемого заказа, пока клиент выби
//рает ингредиенты для тако несколькими запросами.


public class DesignTacoController {
    @ModelAttribute
    public void addIngredientToModel(Model model) {
        List<Ingredient> ingredients = Arrays.asList(
                new Ingredient("FLTO", "Flour Tortilla", Ingredient.Type.WRAP),
                new Ingredient("COTO", "Corn Tortilla", Ingredient.Type.WRAP),
                new Ingredient("GRBF", "Ground Beef", Ingredient.Type.PROTEIN),
                new Ingredient("CARN", "Carnitas", Ingredient.Type.PROTEIN),
                new Ingredient("TMTO", "Diced Tomatoes", Ingredient.Type.VEGGIES),
                new Ingredient("LETC", "Lettuce", Ingredient.Type.VEGGIES),
                new Ingredient("CHED", "Cheddar", Ingredient.Type.CHEESE),
                new Ingredient("JACK", "Monterrey Jack", Ingredient.Type.CHEESE),
                new Ingredient("SLSA", "Salsa", Ingredient.Type.SAUCE),
                new Ingredient("SRCR", "Sour Cream", Ingredient.Type.SAUCE)
        );

        Ingredient.Type[] types = Ingredient.Type.values(); //WRAP, PROTEIN, VEGGIES, CHEESE, SAUCE

        for (Ingredient.Type type : types) {
            model.addAttribute(type.toString().toLowerCase(), filterByType(ingredients, type));
        }
        // список объектов Ingredient, который
        //затем будет помещен в модель. Пока список жестко «зашит» в код. Но
        //в главе 3 мы реализуем его получение из базы данных. Затем список ти
        //пов ингредиентов добавляется в виде атрибута в объект модели Model,
        //который будет передан в вызов showDesignForm(). Model – это объект,
        //в котором данные пересылаются между контроллером и любым пред
        //ставлением, ответственным за преобразование этих данных в размет
        //ку HTML. В конечном итоге данные, помещенные в атрибуты модели,
        //копируются в атрибуты запроса сервлета, где представление найдет
        //их и использует для отображения страницы в браузере пользователя.

    }
    @ModelAttribute(name = "tacoOrder")
    public TacoOrder order() {
        return new TacoOrder(); // передаёт ли в новосозданный TacoOrder данные от бина name = "tacoOrder", что был выще?
    }

    @ModelAttribute(name = "taco")
    public Taco taco() {
        return new Taco();
    }

    @GetMapping
    public String showDesignForm() {
        return "design"; //вернуть представление, тут всё же контроллер
    }

    private Iterable<Ingredient> filterByType(List<Ingredient> ingredients, Ingredient.Type type) { //в чём смысл фильтра, что в него отдали, и что получили и в каком порядке?
        return ingredients.stream().filter(
                x -> x.getType().equals(type))
                .collect(Collectors.toList());
    }
}
