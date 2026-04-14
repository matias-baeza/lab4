public class Perro extends Mascota {
    private String raza;
    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad);
        this.raza = raza;
    }

    @Override
    public void HacerSonido() {
        super.HacerSonido();
        System.out.println("guau");
    }
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("raza: " + raza);
    }
}
