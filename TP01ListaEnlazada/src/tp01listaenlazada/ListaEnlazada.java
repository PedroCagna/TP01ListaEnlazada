/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp01listaenlazada;

/**
 *
 * @author pedri
 */
public class ListaEnlazada {
    private Nodo primero;
   
    private class Nodo{
        private int dato;
        private Nodo siguiente;

        public Nodo(int dato) {
            this.dato = dato;
            this.siguiente = siguiente;
        }
        public Nodo() { //Sobrecargo el metodo
            this.dato = dato;
            this.siguiente = siguiente;
        }
        public int getDato() {
            return dato;
        }

        public void setDato(int dato) {
            this.dato = dato;
        }

        public Nodo getSiguiente() {
            return siguiente;
        }

        public void setSiguiente(Nodo siguiente) {
            this.siguiente = siguiente;
        } 
    }

    public ListaEnlazada() {
        this.primero = null;//Comienza siendo una lista
    }
    public static ListaEnlazada crearLista(){
       return new ListaEnlazada();
    }
    public boolean esVacia(){
        return this.primero == null;
    }
    public ListaEnlazada insertarAlInicio(int x){
        Nodo aux;
        aux = new Nodo(x);
        aux.setSiguiente(this.primero);
        this.primero=aux;
        return this;//Debe devolver la lista
    }
    public ListaEnlazada insertarAlFinal(int x){
        Nodo aux = new Nodo(x);
        if(this.esVacia()){
            this.primero=aux;
        } else {
            Nodo actual = this.primero;
            while(actual.getSiguiente()!=null){
                actual=actual.getSiguiente();
            }
            actual.setSiguiente(aux);
        }
        return this;
    }
    public void mostrar(){
        Nodo actual=this.primero; //se muestra el primer nodo
        while(actual!=null){
            System.out.println(actual.getDato() + " "); //Mientras el nodo sea distinto de null, se muestra
            actual=actual.getSiguiente();
        }
    }
    public int cantidad(){
        int contador;
        
        if(this.esVacia()){
            contador=0;
        } else{
          Nodo aux=this.primero;
          contador=1;
          while(aux.getSiguiente()!=null){
              aux=aux.getSiguiente();
              contador++;
          }
        }
        return contador;
    }
     public ListaEnlazada borrarPrimero(){
         if(this.primero!=null){//Si el primero es nulo, entonces ya es una lista vacia
             this.primero=this.primero.getSiguiente();
         }
         return this;
     }
     public ListaEnlazada borrarUltimo(){
         Nodo anterior =null;
         Nodo aux=this.primero;
         if(this.primero!=null){//que la lista no sea vacia
             while(aux.getSiguiente()!=null){
                 anterior=aux;
                 aux=aux.getSiguiente();
             }
             if(anterior==null){//lista con solo un nodo
                 this.primero=anterior;
             } else {
                 anterior.setSiguiente(null);
             }
         }
         return this;
     }
     public boolean pertenece(int buscado){
         Nodo aux=this.primero;
         while(aux!=null){
             if(aux.getDato() == buscado){
                 return true;
             }
             aux=aux.getSiguiente();//si no es igual, paso al siguiente nodo
         }
         return false;
     }
     public ListaEnlazada borrarConValor(int buscado) {
         Nodo aux = this.primero;
         Nodo anterior = null;
         while (aux != null) {
             if (aux.getDato() == buscado) {
                 if (anterior == null) {
                     this.primero = aux.getSiguiente();
                 } else {
                     anterior.setSiguiente(aux.getSiguiente());
                 }
             } else {
                 anterior = aux;
             }
             aux = aux.getSiguiente();
         }
         return this;
     }
     public int valorEnPosicion(int posicion){
         Nodo aux=this.primero;
         int i=1;
         while(i != posicion && aux!=null){
             aux=aux.getSiguiente();
             i++;
         }
         if(aux!=null){
             return aux.getDato();
         }
         return -1;//Si la lista tiene por ejemplo 5 nodos y busco posicion 10
     }
     public ListaEnlazada insertarEnPosicion(int valor, int posicion) {
         Nodo nuevo = new Nodo(valor);
         Nodo aux = this.primero;
         int i = 1;
         if (posicion == 1) {
             nuevo.setSiguiente(this.primero);
             this.primero = nuevo;
         } else {
             while (i < posicion - 1 && aux != null) {
                 aux = aux.getSiguiente();
                 i++;
             }
             if (aux != null) {
                 nuevo.setSiguiente(aux.getSiguiente());
                 aux.setSiguiente(nuevo);
             }
         }
         return this;
     }

    

}
