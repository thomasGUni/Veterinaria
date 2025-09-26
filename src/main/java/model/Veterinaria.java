package model;

import java.util.ArrayList;

public class Veterinaria {
    private String nombre;
    private ArrayList<Mascota> mascotas;

    public Veterinaria(String nombre) {
        this.nombre = nombre;
        this.mascotas = new ArrayList<>();
    }

    public boolean agregarMascota(Mascota mas) {
        if (buscarPorId(mas.getId()) != null) {
            System.out.println("Ya existe una mascota con ID " + mas.getId());
            return false;
        }
        mascotas.add(mas);
        System.out.println("Mascota agregada: "+mas.getNombre());
        return true;
    }

    public void mostrarMascotas() {
        if (mascotas.isEmpty()) {
            System.out.println("No hay mascotas registradas.");
        } else {
            System.out.println("Mascotas registradas en la veterinaria " + nombre + ":");
            for (Mascota mas : mascotas) {
                System.out.println(mas);
            }
        }
    }

    public Mascota buscarPorId(String id) {
        for (Mascota mas : mascotas) {
            if (mas.getId().equals(id)) {
                return mas;
            }
        }
        return null;
    }

    public boolean actualizarMascota(String id, String nombre, String especie, String raza, byte edad, String color, double peso) {
        Mascota mas = buscarPorId(id);
        if (mas == null) {
            System.out.println("⚠No existe mascota con ID " + id);
            return false;
        }
        mas.setNombre(nombre);
        mas.setEspecie(especie);
        mas.setRaza(raza);
        mas.setEdad((byte) edad);
        mas.setColor(color);
        mas.setPeso(peso);
        System.out.println("Mascota con ID " + id + " actualizada.");
        return true;
    }

    public boolean eliminarMascota(String id) {
        Mascota mas = buscarPorId(id);
        if (mas == null) {
            System.out.println("⚠No existe mascota con ID " + id);
            return false;
        }
        mascotas.remove(mas);
        System.out.println("🗑Mascota con ID " + id + " eliminada.");
        return true;
    }
}
