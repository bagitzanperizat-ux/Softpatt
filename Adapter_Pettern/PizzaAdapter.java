package Adapter_Pettern;

// Adapter соединяет старый класс с новым интерфейсом
public class PizzaAdapter implements Pizza {
    private ItalianPizza italianPizza;

    public PizzaAdapter(ItalianPizza italianPizza) {
        this.italianPizza = italianPizza;
    }

    @Override
    public void bake() {
        italianPizza.bakeItalian();
    }
}

