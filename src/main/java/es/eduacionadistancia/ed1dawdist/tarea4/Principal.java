package es.eduacionadistancia.ed1dawdist.tarea4;

public class Principal {
package es.eduacionadistancia.ed1dawdist.tarea4;

/**
 * Clase principal del programa.
 * Contiene el método main donde se crean y utilizan objetos
 * de las distintas clases del reino animal.
 */
public class Principal {

    /**
     * Método principal que ejecuta el programa.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {

        /*
        Esquema de clases de reino-mamifero        
                      Animal
                        |
                        |
                    Mamifero
                    /       \
                   /         \        
              Perro          Gato
        */

        // Creación de objetos con nombre (usando constructores)
        Animal animal = new Animal("Animal generico");
        Mamifero mamifero = new Mamifero("Mamifero generico");
        Perro toby = new Perro("Toby");
        Gato isidoro = new Gato("Isidoro");

        // Uso de setters (encapsulación)
        isidoro.setPelos(4);

        // Polimorfismo
        animal = isidoro;

        // Casting
        Gato g = (Gato) animal;
        System.out.println("pelos de gato: " + g.getPelos());

        // Array de animales
        Animal array[] = new Animal[4];

        array[0] = animal;
        array[1] = mamifero;
        array[2] = toby;
        array[3] = isidoro;

        // Recorrido del array
        for (int i = 0; i < array.length; i++) {

            if (array[i] instanceof Perro) {
                System.out.println("El objeto " + i + " es un perro");

                Perro p = (Perro) array[i];
                p.ladrar();
            }

            if (array[i] instanceof Gato) {
                System.out.println("El objeto " + i + " es un gato");

                Gato anigato = (Gato) array[i];
                anigato.maullar();
            }
        }
    }
}