import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;


public class MinHeap {
    private List<Integer> elementos;
    private int tamanho;

    public MinHeap() {

        this.elementos = new ArrayList<>();
        this.elementos.add(null);
        this.tamanho = 0;
    }

    public int obterTamanho() {
        return tamanho;
    }

    private int pai(int i) {
        return i / 2;
    }

    private int filhoEsquerdo(int i) {
        return 2 * i;
    }

    private int filhoDireito(int i) {
        return 2 * i + 1;
    }

    private void trocar(int i, int j) {
        int temp = elementos.get(i);
        elementos.set(i, elementos.get(j));
        elementos.set(j, temp);
    }

    private void minHeapificar(int i) {
        int esquerdo = filhoEsquerdo(i);
        int direito = filhoDireito(i);
        int menor = i;

        if (esquerdo <= tamanho && elementos.get(esquerdo) < elementos.get(menor)) {
            menor = esquerdo;
        }
        if (direito <= tamanho && elementos.get(direito) < elementos.get(menor)) {
            menor = direito;
        }

        if (menor != i) {
            trocar(i, menor);
            minHeapificar(menor);
        }
    }

    public void inserir(int chave) {
        elementos.add(chave);
        tamanho++;
        int i = tamanho;

        while (i > 1 && elementos.get(pai(i)) > elementos.get(i)) {
            trocar(i, pai(i));
            i = pai(i);
        }
    }

    public int extrairMinimo() {
        if (tamanho == 0) {
            throw new NoSuchElementException("Heap está vazio.");
        }
        int valorMinimo = elementos.get(1);
        elementos.set(1, elementos.get(tamanho));
        elementos.remove(tamanho);
        tamanho--;
        if (tamanho > 0) {
            minHeapificar(1);
        }
        return valorMinimo;
    }

    @Override
    public String toString() {

        return elementos.subList(1, elementos.size()).toString();
    }
}