public class App {
    public static void main(String[] args) throws Exception {
        
        //  VAMOS A CREAR UNA LISTA DE STRING SENCILLA
        Lista<String> lista = new ArrayList<>();

        System.out.println("¿La lista esta vacia?" + lista.esVacia());

        // VAMOS A PROBAR LA INSERCION
        lista.agregarFinal("Z");
        lista.agregarFinal("Y");
        lista.agregarInicio("X");  //X,Z,Y
        lista.agregarPosicion("A-B", 2);// X,Z,A-B,Y
        lista.agregarElemento("W");// X, Z, A-B, Y, W

        System.out.println("Elementos: " + lista.numElementos());
        System.out.println("Consultando la posicion 3 es: " + lista.consultar(3));


        // ITERATOR FOR-EACH
        System.out.println("RECORRIDO: ");
        for(String elemento: lista){
            System.out.println(elemento + " ");
        }
        System.out.println();

        //PROBAMOS LAS ELIMINACIONES
         System.out.println("Eliminar inicio: " + lista.eliminarElementoInicio()); // A
        System.out.println("Eliminar final: " + lista.eliminarElementoFinal());   // D
        System.out.println("Eliminar posicion 1: " + lista.eliminarElementoPosicion(1)); // B-C

        System.out.print("Recorrido final: ");
        for (String elemento : lista) {
            System.out.print(elemento + " ");
        }
        System.out.println();

        //CONVERTIMOS EL ARREGLO
        String[] arreglo = lista.convertirArreglo();
        System.out.println("El tamaño del arreglo es: " + arreglo.length);

        //LIMPIAMOS LAS LISTAS
        lista.limpiarLista();
        System.out.println("¿La lista esta vacia despues de limpiar?" + lista.esVacia());
       /**
       EN LA SALIDA DE ESTE METODO, DA TRUE... PERO PQ? SI AL POSICION EJEMPLO 2==0 NO ES IGUAL, DEBERIA DE DAR FALSE
       BUENO ESTO PASA PQ DESPUES DE LLAMAR, EL INDICE QUEDA EL 0, ASI QUE EL ESVACIA CUMPLE CON EL 0==0 QUE DESPUES DE LIMPIAR
       DARA TRUE Y YAP 
       
       **/
        
    }
}
