//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

//import org.example.Pila.Pila;
//import org.example.lista.DobleLista;
//import org.example.lista.ListaSimple;

// Dejé comentados los import, pues asi si me funcionaba el código.
// Dejé comentados algunas lineas de código para que se apreciaran todas las pruebas y no se
// iterrumpiera por las excepciones

public class Main {
    public static void main(String[] args) {
        //1.LISTA SIMPLE
        ListaSimple lista = new ListaSimple();

            //Agregar al inicio
        lista.agregarInicio(10);
        lista.agregarInicio(5);
        System.out.println(lista.imprimir());
        System.out.println("Size = " + lista.size());

            //Agregar al final
        lista.agregarFinal(20);
        System.out.println(lista.imprimir());

            //Buscar Valor
        System.out.println("El nodo 10 existe? " + lista.buscarValor(10));
        System.out.println("El nodo 99 existe? " + lista.buscarValor(99));

            //Remover Inicio
        System.out.println(lista.removerInicio());
        System.out.println(lista.removerInicio());
        System.out.println(lista.removerInicio());
        //System.out.println(lista.removerInicio()); //Para que marque error


        //1.LISTA DOBLEMENTE ENLAZADA
        DobleLista dobleLista = new DobleLista();

            //Agregar al final
        dobleLista.agregarFinal("A");
        dobleLista.agregarFinal("B");

            //Agregar al inicio
        dobleLista.agregarInicio("Z");
        System.out.println(dobleLista.imprimir());

            //Remover Final
        System.out.println(dobleLista.removerFinal());
        System.out.println("Lista actualizada: " + dobleLista.imprimir());
        System.out.println(dobleLista.removerFinal());
        System.out.println("Lista actualizada: " + dobleLista.imprimir());
        System.out.println(dobleLista.removerFinal());
        System.out.println("Lista actualizada: " + dobleLista.imprimir());
        //System.out.println(dobleLista.removerFinal()); //Para que marque error


        //1.PILA
        Pila pila = new Pila();

            //Agregar a la pila
        pila.push(1);
        pila.push(2);
        pila.push(3);

            //Mostrar tope de la pila
        System.out.println("Tope de la pila: " + pila.peek());

            //Eliminar tope de la pila
        System.out.println("Número a desapilar: " + pila.pop());
        System.out.println("Número a desapilar: " + pila.pop());
        pila.pop();

            //Chequear si pila isEmpty()
        System.out.println("Pila está vacía? " + pila.isEmpty());
        pila.pop(); //Para que marque error
    }
}