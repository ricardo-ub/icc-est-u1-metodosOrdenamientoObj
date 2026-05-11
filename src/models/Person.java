package models;

public class Person {
    private String nombre;
    private int edad;
    private int[] notas;

    public Person(String nombre, int edad, int[] notas) {
        this.nombre = nombre;
        this.edad = edad;
        this.notas = notas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public int[] getNotas() {
        return notas;
    }

    public void setNotas(int[] notas) {
        this.notas = notas;
    }

    @Override
    public String toString() {
        return "Person " + nombre + ", " + edad + ", Avr: " + getPromedio()+ ", vN: " + getNameValue();
    }

    public int getPromedio(){
        //Calcular el promedio de las notas
        //Sumo todas las notas y luego divido por la cantidad de notas
        int sum = 0;
        for (int nota : notas) {
            sum += nota;
        }
        return sum / notas.length;
    }

    public int getNameValue() {
        int value = 0;
        for (int i = 0; i < nombre.length(); i++) {
            char letra = nombre.toLowerCase().charAt(i);
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                value += 5;
            } else {
                value += edad; 
            }
        }
        return value;
    }
}
