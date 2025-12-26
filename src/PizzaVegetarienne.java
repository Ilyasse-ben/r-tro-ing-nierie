public class PizzaVegetarienne extends Pizza {
    FabriqueIngredientsPizza fabriqueIngredients;


    public PizzaVegetarienne(FabriqueIngredientsPizza fabriqueIngredients) {
        this.fabriqueIngredients = fabriqueIngredients;
    }

    @Override
    public void preparer() {
        System.out.println("Préparation de " + nom);
        sauce = fabriqueIngredients.creerSauce();
        fromage = fabriqueIngredients.creerFromage();
    }
}
