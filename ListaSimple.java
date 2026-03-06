//import org.example.nodos.Nodo
public class ListaSimple<T> {
    private Nodo<T> cabeza = null;
    private Nodo<T> cola = null;
    private int size = 0;

    public void agregarInicio(T valor){
        Nodo<T> nuevoNodo = new Nodo(valor);
        if(this.size==0) {
            this.cabeza = nuevoNodo;
            this.cola = nuevoNodo;
        } else{
            nuevoNodo.siguiente = this.cabeza;
            this.cabeza = nuevoNodo;
        }
        ++this.size;
    }

    public void agregarFinal(T valor){
        Nodo<T> nuevoNodo = new Nodo(valor);
        if(this.size==0){
            this.cabeza = nuevoNodo;
            this.cola = nuevoNodo;
        } else{
            this.cola.siguiente = nuevoNodo;
            this.cola = nuevoNodo;
        }
        ++this.size;
    }

    public T removerInicio(){
        if(this.size==0){
            throw new IllegalStateException("Lista vacía: No hay nada que eliminar.");
        } else{
            T removido = (T)this.cabeza.dato;
            this.cabeza = this.cabeza.siguiente;
            --this.size;

            if(this.size==0){
                this.cola = null;
            }

            return removido;
        }
    }

    public boolean buscarValor(T valor){
        for(Nodo<T> actual = this.cabeza; actual != null; actual = actual.siguiente){
            if(valor==null){
                if(actual.dato==null){
                    return true;
                }
            } else if(valor.equals(actual.dato)){
                return true;
            }
        }
        return false;
    }

    public int size(){
        return this.size;
    }

    public String imprimir(){
        StringBuilder imprimir = new StringBuilder();
        imprimir.append("[");
        Nodo<T> actual = this.cabeza;

        while(actual != null){
            imprimir.append(actual.dato);
            actual = actual.siguiente;
            if(actual != null){
                imprimir.append(" -> ");
            }
        }
        imprimir.append("]");
        return imprimir.toString();
    }
}
