public class ArvoreLivros {

    private No raiz;

    public void inserir(Livro livro) {
        raiz = inserirRec(raiz, livro);
    }

    private No inserirRec(No atual, Livro livro) {

        if (atual == null) {
            return new No(livro);
        }

        if (livro.compareTo(atual.getLivro()) < 0) {
            atual.setEsquerda(
                    inserirRec(atual.getEsquerda(), livro)
            );
        } else if (livro.compareTo(atual.getLivro()) > 0) {
            atual.setDireita(
                    inserirRec(atual.getDireita(), livro)
            );
        }

        return atual;
    }

    public Livro buscar(String titulo) {
        return buscarRec(raiz, titulo);
    }

    private Livro buscarRec(No atual, String titulo) {

        if (atual == null) {
            return null;
        }

        int resultado =
                titulo.compareToIgnoreCase(
                        atual.getLivro().getTitulo());

        if (resultado == 0) {
            return atual.getLivro();
        }

        if (resultado < 0) {
            return buscarRec(atual.getEsquerda(), titulo);
        }

        return buscarRec(atual.getDireita(), titulo);
    }

    public void exibirEmOrdem() {
        emOrdemRec(raiz);
    }

    private void emOrdemRec(No atual) {

        if (atual != null) {
            emOrdemRec(atual.getEsquerda());
            System.out.println(atual.getLivro());
            emOrdemRec(atual.getDireita());
        }
    }

    public void exibirPreOrdem() {
        preOrdemRec(raiz);
    }

    private void preOrdemRec(No atual) {

        if (atual != null) {
            System.out.println(atual.getLivro());
            preOrdemRec(atual.getEsquerda());
            preOrdemRec(atual.getDireita());
        }
    }

    public void exibirPosOrdem() {
        posOrdemRec(raiz);
    }

    private void posOrdemRec(No atual) {

        if (atual != null) {
            posOrdemRec(atual.getEsquerda());
            posOrdemRec(atual.getDireita());
            System.out.println(atual.getLivro());
        }
    }

    public void remover(String titulo) {
        raiz = removerRec(raiz, titulo);
    }

    private No removerRec(No atual, String titulo) {

        if (atual == null) {
            return null;
        }

        int resultado =
                titulo.compareToIgnoreCase(
                        atual.getLivro().getTitulo());

        if (resultado < 0) {
            atual.setEsquerda(
                    removerRec(atual.getEsquerda(), titulo)
            );
        } else if (resultado > 0) {
            atual.setDireita(
                    removerRec(atual.getDireita(), titulo)
            );
        } else {

            if (atual.getEsquerda() == null &&
                atual.getDireita() == null) {
                return null;
            }

            if (atual.getEsquerda() == null) {
                return atual.getDireita();
            }

            if (atual.getDireita() == null) {
                return atual.getEsquerda();
            }

            No sucessor = obterMenorNo(atual.getDireita());

            atual.setLivro(sucessor.getLivro());

            atual.setDireita(
                    removerRec(
                            atual.getDireita(),
                            sucessor.getLivro().getTitulo()
                    )
            );
        }

        return atual;
    }

    private No obterMenorNo(No no) {

        No atual = no;

        while (atual.getEsquerda() != null) {
            atual = atual.getEsquerda();
        }

        return atual;
    }
}
