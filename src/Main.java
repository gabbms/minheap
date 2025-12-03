// Exemplo de uso
public static void main(String[] args) {
    MinHeap heapMinimo = new MinHeap();

    System.out.println("Inserindo elementos: 10, 5, 15, 3, 7, 20");
    for (int val : new int[]{10, 5, 15, 3, 7, 20}) {
        heapMinimo.inserir(val);
    }

    System.out.println("Heap após inserções: " + heapMinimo);

    System.out.println("\nExtraindo o mínimo (extrairMinimo):");

    int min1 = heapMinimo.extrairMinimo();
    System.out.println("Mínimo extraído: " + min1);
    System.out.println("Heap após 1ª extração: " + heapMinimo);

    int min2 = heapMinimo.extrairMinimo();
    System.out.println("Mínimo extraído: " + min2);
    System.out.println("Heap após 2ª extração: " + heapMinimo);

    int min3 = heapMinimo.extrairMinimo();
    System.out.println("Mínimo extraído: " + min3);
    System.out.println("Heap após 3ª extração: " + heapMinimo);

    System.out.println("\nExtraindo o restante:");
    while (heapMinimo.obterTamanho() > 0) {
        System.out.println("Mínimo extraído: " + heapMinimo.extrairMinimo());
    }

    System.out.println("Heap final: " + heapMinimo);

    try {
        System.out.print("\nTentando extrair de um heap vazio: ");
        heapMinimo.extrairMinimo();
    } catch (NoSuchElementException e) {
        System.out.println(e.getMessage());
    }
}
