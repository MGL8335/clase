package start;

public class HolaMundoIntelliJ {

    public static void main(String[] args) {

        // Comentario de una sola línea
        /**
         *  Comentarios de
         *  multiples líneas
         * */


        // Sintaxis de variables
        String nombre;
        String nombreCompleto;
        String nombre_completo;
        String nombre123;

        String edad_maxima;

        /**
         * Los tipos de datos se usan para indicar
         * que voy a guardar en una variable
         * */

        // String = guardar texto
        String name = "Fulanito";
        String fullName = "Pancracia María Sther de la Roca";
        String firstName = "Torres";
        String lastName = "Perez";
        String cedula = "123456";

        System.out.println(name.length());



        // int = guarda números
        int edad = 38;
        int estatura = 182;
        int peso = 98;

        // float = guarda números decimal de máximo 2 decimales
        float gravedadTierra = 9.8f;

        // double = guarda números decimales de mas de 2 decimales
        double pi = 3.1416;

        // boolean = me permite saber si algo es verdadero o falso
        boolean mayorEdad = false;
        boolean numeroPar = true;

        // Ejercicio práctico
        /**
         * Programa que calcula el promedio de 4 edades
         * */

        int edad1 = 38;
        int edad2 = 20;
        int edad3 = 17;
        int edad4 = 18;
        int sumaEdad = edad1 + edad2 + edad3 + edad4;

        //System.out.println("Suma de edades: " + sumaEdad);
        Double promedio = (double) sumaEdad / 4;

        //System.out.println("El promedio es: " + promedio);

        // Crear un programa que me diga si alguien es mayor o menor de edad

        int age = 17;

//        if (age >= 18) {
//            System.out.println("Usted es mayor de edad!, ya puede tomar Bailys");
//        } else {
//            System.out.println("Usted es menor de edad, vaya a dormir!");
//        }



    }

}