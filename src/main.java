public class main {
    public static void main(String[]args) {
        Perro firulais = new Perro("pepe", 4, "Salchicha");
        Perro firulais2 = new Perro("jose", 2, "Chihuahua"); //no se como se escribe la raza
        Gato michi = new Gato("mixifu", 5, true);
        Gato michi2 = new Gato("cruz", 3, false);

        System.out.println("Informacion de Pepe:");
        firulais.mostrarInfo();
        firulais.HacerSonido();
        System.out.println("Informacion de jose:");
        firulais2.mostrarInfo();
        firulais2.HacerSonido();
        System.out.println("Informacion de mixifu:");
        michi.mostrarInfo();
        michi.HacerSonido();
        System.out.println("Informacion de cruz:");
        michi2.mostrarInfo();
        michi2.HacerSonido();
    }
}
