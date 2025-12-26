public class PizzaFromage extends Pizza {
    FabriqueIngredientsPizza fabriqueIngredients;

    public PizzaFromage(FabriqueIngredientsPizza fabriqueIngredients) {
        this.fabriqueIngredients = fabriqueIngredients;
    }

    public void preparer() {
        System.out.println("Préparation de " + nom);
        sauce = fabriqueIngredients.creerSauce();
        fromage = fabriqueIngredients.creerFromage();
    }
}
