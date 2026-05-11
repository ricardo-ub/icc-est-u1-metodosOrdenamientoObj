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


    // Metodo que ordena persona por el promedio sus notas
    public void sortPersonByAvrNotas(Person[] personas){
        for (int i = 0; i < personas.length; i++) {
            int index = i;
            for (int j = i + 1; j < personas.length; j++) {
                //Comparacion para actualizar el indice del menor promedio
                if (personas[j].getPromedio() < personas[index].getPromedio())
                    index = j;       
            }
            //Pregunto si el index es diferente de i entonces cambio posiciones
            if (i!=index) {
                Person aux = personas[i];
                personas[i] = personas[index];
                personas[index] = aux;
            }
        }
    }


    //Ordenar el arreglo de personas por un valor de su nombre
    //El valor del nombre sera la cantidad de letras del nombre
    //donde las vocales valen 5 y las consonantes el valor de la edad
    //Ej: Juan 20                           Ej: Ana 85
    //20 + 5 + 5 + 20 = 50                  5 + 80 + 5 = 90
    public void sortPersojByNameValue(Person[] personas){
        for (int i = 0; i < personas.length; i++) {
            int index = i;
            for (int j = i + 1; j < personas.length; j++) {
                //Comparacion para actualizar el indice del menor valor del nombre
                if (personas[j].getNameValue() < personas[index].getNameValue())
                    index = j;      
            }
            //Pregunto si el index es diferente de i entonces cambio posiciones
            if (i!=index) {
                Person aux = personas[i];
                personas[i] = personas[index];
                personas[index] = aux;
            }
        }
    }

}


