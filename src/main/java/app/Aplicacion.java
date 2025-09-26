package app;
import model.Mascota;
import model.Veterinaria;


public class Aplicacion {
    public static void main(String[] args) {

        Veterinaria vet = new Veterinaria("Amigos peludos");

        Mascota mas1 = new Mascota("ID1", "Bruno", "Perro", "Pug", (byte)5, "Negro", 10.5);
        mas1.agregarEnfermedad("Otitis");
        mas1.agregarEnfermedad("Parvovirosis");

        Mascota mas2 = new Mascota("ID2", "isis", "Gato", "Siames", (byte)6, "Naranja", 3.4);
        mas2.agregarEnfermedad("Gripe felina");

        vet.agregarMascota(mas1);
        vet.agregarMascota(mas2);

        Mascota repetida = new Mascota("ID1", "Bobby", "Perro", "Beagle", (byte)4, "Blanco", 12.0);
        vet.agregarMascota(repetida);

        vet.mostrarMascotas();

        Mascota buscada = vet.buscarPorId("ID2");
        if (buscada != null) {
            System.out.println("Mascota encontrada: " + buscada);
        } else {
            System.out.println("Mascota no encontrada.");
        }
    }
}