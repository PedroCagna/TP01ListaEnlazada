/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp01listaenlazada;

/**
 *
 * @author pedri
 */
public class TP01ListaEnlazada {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        ListaEnlazada lista;
        lista=ListaEnlazada.crearLista(); //creamos la lista
        System.out.println(lista.esVacia()); //si esta vacia el primer elemento devuelve true
        //Probar funcion de insertar al inicio luego en esta linea
        lista.insertarAlInicio(5);
        lista.insertarAlFinal(7);
        lista.insertarAlInicio(10);
        lista.insertarAlFinal(9);
        lista.insertarAlInicio(2);
        lista.mostrar();
        System.out.println("La lista tiene " + lista.cantidad() + " Nodos");
        lista.borrarPrimero();
        lista.mostrar();
        lista.borrarUltimo();
        lista.mostrar();
        System.out.println(lista.pertenece(5));
        System.out.println(lista.pertenece(9));

        System.out.println("Valor en la posicion 2: " + lista.valorEnPosicion(2));

        lista.insertarEnPosicion(99, 2);
        lista.mostrar();

        lista.insertarAlFinal(5);
        lista.insertarAlInicio(5);
        lista.mostrar();

        lista.borrarConValor(5);
        lista.mostrar();

        System.out.println(lista.esVacia());
    }
    
}
