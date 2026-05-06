package controllers;

import models.Person;

public class PersonController {
    
    //Metodo que ordena un arreglo de persona
    //por su EDAD (age), con metodo insercion
    public void sortPersonsByAge(Person [] personas) {
        for (int i = 1; i < personas.length; i++) {
            Person aux = personas[i];
            int j = i - 1;
            while (j >= 0 && personas[j].getEdad() > aux.getEdad()) {
                personas[j+1] = personas[j];
                j--;
            }
            personas[j + 1] = aux;
        }
    }

    public void sortPersonsByName(Person [] personas) {
        for (int i = 1; i < personas.length; i++) {
            Person aux = personas[i];
            int j = i - 1;
            while (j >= 0 && personas[j].getNombre().compareTo(aux.getNombre()) > 0) {
                personas[j+1] = personas[j];
                j--;
            }
            personas[j + 1] = aux;
        }
    }
}
