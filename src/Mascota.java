class Mascota {
    protected String nombre;
    protected int edad;
    public Mascota(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }
    public void HacerSonido(){
        System.out.println("El animal hace: ");
    }
    public void mostrarInfo(){
        System.out.println("nombre: " +nombre + " edad: " + edad);
    }
}
