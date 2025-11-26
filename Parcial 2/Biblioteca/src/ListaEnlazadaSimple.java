public class ListaEnlazadaSimple {
    private Nodo inicio;
    private int cantidad;

    public Nodo getInicio(){return inicio;}
    public int getCantidad(){
        return cantidad;
    }
    
    public ListaEnlazadaSimple(){
        this.inicio = null;
        this.cantidad = 0;
    }
    //Agregar 
    public void agregar(Object dato){
        Nodo nuevoNodo = new Nodo(dato);
        if(inicio == null){
            inicio = nuevoNodo;
        } else {
            Nodo actual = inicio;
            while(actual.getSiguiente() != null){
                actual = actual.getSiguiente();
            }
            actual.setSiguiente(nuevoNodo);
        }
        cantidad++;
    }
    //Eliminar
    public boolean eliminar(Object dato) {
    if (inicio == null) {
        return false;
    }
    if (inicio.getDato().equals(dato)) {
        inicio = inicio.getSiguiente();
        cantidad--;
        return true;
    }
    Nodo actual = inicio;
    while (actual.getSiguiente() != null) {
        if (actual.getSiguiente().getDato().equals(dato)) {
            actual.setSiguiente(actual.getSiguiente().getSiguiente());
            cantidad--;
            return true;
        }   
        actual = actual.getSiguiente();
    }
    return false;
    }
    //Buscar
    public boolean buscar(Object dato){
        Nodo actual = inicio;
        while(actual != null){
            if(actual.getDato().equals(dato)){
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }
        // Obtener tamaño
    public int size() {
        return cantidad;
    }

    // Obtener elemento por índice
    public Object get(int index) {
        if (index < 0 || index >= cantidad) {
            throw new IndexOutOfBoundsException("Índice fuera de rango");
        }

        Nodo actual = inicio;
        for (int i = 0; i < index; i++) {
            actual = actual.getSiguiente();
        }

        return actual.getDato();
    }

    
}

