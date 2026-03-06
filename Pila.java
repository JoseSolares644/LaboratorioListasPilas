//import org.example.nodos.Nodo;
public class Pila<T> {
    private Nodo<T> tope = null;
    private int size = 0;

    public void push(T valor){
        Nodo<T> nuevoNodo = new Nodo(valor);
        nuevoNodo.siguiente = this.tope;
        this.tope = nuevoNodo;
        ++this.size;
    }

    public T pop(){
        if(this.isEmpty()){
            throw new IllegalStateException("Pila vacía: No hay nada que extraer.");
        } else{
            T removido = (T)this.tope.dato;
            this.tope = this.tope.siguiente;
            --this.size;
            return removido;
        }
    }

    public T peek(){
        if(this.isEmpty()){
            throw new IllegalStateException("Pila vacía: No hay nada que consultar.");
        } else{
            return (T)this.tope.dato;
        }
    }

    public boolean isEmpty(){
        return this.size==0;
    }

    public int size(){
        return this.size;
    }

    public String imprimir(){
        StringBuilder imprimir = new StringBuilder("Tope -> [");
        Nodo<T> actual = this.tope;

        while(actual != null){
            imprimir.append(actual.dato);
            actual = actual.siguiente;
            if(actual != null){
                imprimir.append(", ");
            }
        }
        imprimir.append("]");
        return imprimir.toString();
    }
}
