package model;
import java.util.ArrayList;
import java.util.List;

public class Mascota {
    private String id;
    private String nombre;
    private String especie;
    private String raza;
    private byte edad;
    private String color;
    private double peso;
    private List<String> enfermedades;


    public Mascota(String id, String nombre, String especie, String raza, byte edad, String color, double peso) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.color = color;
        this.peso = peso;
        this.enfermedades = new ArrayList<>();
    }


    public String getId() {
        return id;}
    public void setId(String id) {
        this.id = id;}
    public String getNombre() {
        return nombre;}
    public void setNombre(String nombre) {
        this.nombre = nombre;}
    public String getEspecie() {
        return especie;}
    public void setEspecie(String especie) {
        this.especie = especie;}
    public String getRaza() {
        return raza;}
    public void setRaza(String raza) {
        this.raza = raza;}
    public byte getEdad() {
        return edad;}
    public void setEdad(byte edad) {
        this.edad = edad;}
    public String getColor() {
        return color;}
    public void setColor(String color) {
        this.color = color;}
    public double getPeso() {
        return peso;}
    public void setPeso(double peso) {
        this.peso = peso;}
    public List<String> getEnfermedades() {
        return enfermedades;}
    public void setEnfermedades(List<String> enfermedades) {
        this.enfermedades = enfermedades;}

    public void agregarEnfermedad(String enfermedad) {
        enfermedades.add(enfermedad);}

    @Override
    public String toString() {
        return "Mascota {" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", raza='" + raza + '\'' +
                ", edad=" + edad +
                ", color='" + color + '\'' +
                ", peso=" + peso +
                ", enfermedades=" + enfermedades +
                '}';
    }
}