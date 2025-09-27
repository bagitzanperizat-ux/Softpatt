package Adapter_Pettern;

public class main {
    public static void main(String[] args) {
        ItalianPizza oldPizza = new ItalianPizza();
        Pizza pizza = new PizzaAdapter(oldPizza);

        pizza.bake(); // теперь можем использовать как обычную пиццу
    }
}

