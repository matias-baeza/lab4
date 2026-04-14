public class Gato extends Mascota {
    private boolean esDeInterior;

    public Gato(String nombre, int edad, boolean esDeInterior) {
        super(nombre, edad);
        this.esDeInterior = esDeInterior;
    }

    @Override
    public void HacerSonido() {
        super.HacerSonido();
        System.out.println("miau");
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        if (esDeInterior == true) {
            System.out.println("es de interior");
        } else {
            System.out.println("es de exterior");
        }
    }
}
