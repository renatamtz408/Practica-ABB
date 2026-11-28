public class ABB {

    private Nodo raiz;

    public ABB() {
        this.raiz = null;
    }

    public Nodo getRaiz() {
        return raiz;
    }

    public void setRaiz(Nodo raiz) {
        this.raiz = raiz;
    }

    public boolean estaVacio() {
        return raiz == null;
    }

    public void liberar() {
        liberarRec(raiz);
        raiz = null;
    }

    private void liberarRec(Nodo actual) {
        if (actual != null) {
            liberarRec(actual.getIzq());
            liberarRec(actual.getDer());
            actual.setIzq(null);
            actual.setDer(null);
        }
    }

    public void preOrder() {
        preOrderRec(raiz);
        System.out.println();
    }

    private void preOrderRec(Nodo actual) {
        if (actual != null) {
            System.out.print(actual.getDato() + "  ");
            preOrderRec(actual.getIzq());
            preOrderRec(actual.getDer());
        }
    }

    public void inOrder() {
        inOrderRec(raiz);
        System.out.println();
    }

    private void inOrderRec(Nodo actual) {
        if (actual != null) {
            inOrderRec(actual.getIzq());
            System.out.print(actual.getDato() + "  ");
            inOrderRec(actual.getDer());
        }
    }

    public void postOrder() {
        postOrderRec(raiz);
        System.out.println();
    }

    private void postOrderRec(Nodo actual) {
        if (actual != null) {
            postOrderRec(actual.getIzq());
            postOrderRec(actual.getDer());
            System.out.print(actual.getDato() + "  ");
        }
    }
    public Nodo buscarNodo(String palabra) {
        return buscarNodoRec(raiz, palabra);
    }

    private Nodo buscarNodoRec(Nodo actual, String palabra) {
        if (actual == null) {
            return null;
        }
        int cmp = palabra.compareToIgnoreCase(actual.getDato());
        if (cmp == 0) {
            return actual;
        }
        if (cmp < 0) {
            return buscarNodoRec(actual.getIzq(), palabra);
        }
        return buscarNodoRec(actual.getDer(), palabra);
    }

    public int buscarNivel(String palabra) {
        return buscarNivelRec(raiz, palabra, 0);
    }

    private int buscarNivelRec(Nodo actual, String palabra, int nivel) {
        if (actual == null) {
            return -1;
        }
        int cmp = palabra.compareToIgnoreCase(actual.getDato());
        if (cmp == 0) {
            return nivel;
        }
        if (cmp < 0) {
            return buscarNivelRec(actual.getIzq(), palabra, nivel + 1);
        }
        return buscarNivelRec(actual.getDer(), palabra, nivel + 1);
    }

    public void insertar(String palabra) {
        raiz = insertarRec(raiz, palabra);
    }

    private Nodo insertarRec(Nodo actual, String palabra) {
        if (actual == null) {
            return new Nodo(palabra);
        }
        int cmp = palabra.compareToIgnoreCase(actual.getDato());
        if (cmp <= 0) {
            actual.setIzq(insertarRec(actual.getIzq(), palabra));
        } else {
            actual.setDer(insertarRec(actual.getDer(), palabra));
        }
        return actual;
    }

    // Buscar padre de un nodo
    private Nodo buscarPadre(Nodo actual, Nodo objetivo) {
        if (actual == null || objetivo == null || actual == objetivo) {
            return null;
        }
        if (actual.getIzq() == objetivo || actual.getDer() == objetivo) {
            return actual;
        }
        Nodo izq = buscarPadre(actual.getIzq(), objetivo);
        if (izq != null) {
            return izq;
        }
        return buscarPadre(actual.getDer(), objetivo);
    }

    public Nodo eliminar(String palabra) {
        Nodo objetivo = buscarNodo(palabra);
        if (objetivo == null) {
            return null;
        }

        // Dos hijos se intercambian con el mayor del subárbol izquierdo
        if (objetivo.getIzq() != null && objetivo.getDer() != null) {
            Nodo predecesor = objetivo.getIzq();
            while (predecesor.getDer() != null) {
                predecesor = predecesor.getDer();
            }
            String temp = objetivo.getDato();
            objetivo.setDato(predecesor.getDato());
            predecesor.setDato(temp);
            return eliminarNodoConcreto(predecesor);
        }

        // Caso 1 (sin hijos) o Caso 2 (un hijo)
        return eliminarNodoConcreto(objetivo);
    }

    private Nodo eliminarNodoConcreto(Nodo objetivo) {
        Nodo padre = buscarPadre(raiz, objetivo);
        Nodo hijo = (objetivo.getIzq() != null) ? objetivo.getIzq() : objetivo.getDer();

        if (padre == null) {
            raiz = hijo;
        } else if (padre.getIzq() == objetivo) {
            padre.setIzq(hijo);
        } else {
            padre.setDer(hijo);
        }

        objetivo.setIzq(null);
        objetivo.setDer(null);
        return objetivo;
    }

    public boolean modificar(String palabraVieja, String palabraNueva) {
        Nodo eliminado = eliminar(palabraVieja);
        if (eliminado == null) {
            return false;
        }
        insertar(palabraNueva);
        return true;
    }
}
