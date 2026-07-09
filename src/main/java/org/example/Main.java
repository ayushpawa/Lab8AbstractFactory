package org.example;

public class Main {
    public static void main(String[] args) {
        /*
         * Abstract Factory was chosen because this problem contains multiple
         * product families (Top, Pants, Shoes) and multiple variants
         * (Professional, Casual, Party). The Abstract Factory pattern ensures
         * compatible objects are created together while allowing new styles to
         * be added without modifying existing code.
         */
        GarmentFactory professionalFactory = new ProfessionalFactory();
        demonstrateOutfit("Professional outfit", professionalFactory);

        GarmentFactory casualFactory = new CasualFactory();
        demonstrateOutfit("Casual outfit", casualFactory);

        GarmentFactory partyFactory = new PartyFactory();
        demonstrateOutfit("Party outfit", partyFactory);
    }

    private static void demonstrateOutfit(String outfitName, GarmentFactory factory) {
        System.out.println(outfitName + ":");

        Top top = factory.createTop();
        Pants pants = factory.createPants();
        Shoes shoes = factory.createShoes();

        top.wear();
        pants.wear();
        shoes.wear();

        System.out.println();
    }
}
