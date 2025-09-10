class ListaNumeroSomatorio extends ListaNumeros {
    public int somaMaioresQue10() {
        int soma = 0;
        NodoInt atual = super.inicio;
        while (atual != null) {
            if (atual.valor > 10) soma += atual.valor;
            atual = atual.proximo;
        }
        return soma;
    }

    public int somaMenoresOuIguais10() {
        int soma = 0;
        NodoInt atual = super.inicio;
        while (atual != null) {
            if (atual.valor <= 10) soma += atual.valor;
            atual = atual.proximo;
        }
        return soma;
    }
}
