//import org.example.nodos.NodoDoble;
public class DobleLista<T> {
    private NodoDoble<T> cabeza = null;
    private NodoDoble<T> cola = null;
    private int size = 0;

    public void agregarInicio(T valor){
        NodoDoble<T> nuevoNodo = new NodoDoble(valor);
        if(this.size==0){
            this.cabeza = nuevoNodo;
            this.cola = nuevoNodo;
        } else{
            nuevoNodo.siguiente = this.cabeza;
            this.cabeza.anterior = nuevoNodo;
            this.cabeza = nuevoNodo;
        }
        ++this.size;
    }

    public void agregarFinal(T valor){
        NodoDoble<T> nuevoNodo = new NodoDoble(valor);
        if (this.size==0){
            this.cabeza = nuevoNodo;
            this.cola = nuevoNodo;
        } else{
            this.cola.siguiente = nuevoNodo;
            nuevoNodo.anterior = this.cola;
            this.cola = nuevoNodo;
        }
        ++this.size;
    }

    public T removerFinal(){
        if(this.size==0){
            throw new IllegalStateException("Lista doble vacía: No hay nada que eliminar.");
        } else{
            T removido = (T)this.cola.dato;
            if(this.size==1){
                this.cabeza = null;
                this.cola = null;
            } else{
                this.cola = this.cola.anterior;
                this.cola.siguiente = null;
            }
            --this.size;
            return removido;
        }
    }

    public int size(){
        return this.size;
    }

    public String imprimir(){
        StringBuilder imprimir = new StringBuilder();
        imprimir.append("[");
        NodoDoble<T> actual = this.cabeza;

        while(actual != null){
            imprimir.append(actual.dato);
            actual = actual.siguiente;
            if(actual != null){
                imprimir.append(" <-> ");
            }
        }
        imprimir.append("]");
        return imprimir.toString();
    }

}
