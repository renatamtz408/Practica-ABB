public class Nodo {
    private String dato;
    private Nodo izq;
    private Nodo der;

    public Nodo(String dato) {
        this.dato = dato;
        this.izq = null;
        this.der = null;
    }

    public String getDato() {
        return dato;
    }

    public void setDato(String dato) {
        this.dato = dato;
    }

    public Nodo getIzq() {
        return izq;
    }

    public void setIzq(Nodo izq) {
        this.izq = izq;
    }

    public Nodo getDer() {
        return der;
    }

    public void setDer(Nodo der) {
        this.der = der;
    }
}