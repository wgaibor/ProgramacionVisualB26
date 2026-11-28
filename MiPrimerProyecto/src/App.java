public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hola mundo");
        Estudiante analia = new Estudiante();
        analia.nombre = "Analia Beltran";
        analia.setDni("1201231567");
        System.out.println(analia.nombre);
        System.out.println(analia.saludar());
    }
}
