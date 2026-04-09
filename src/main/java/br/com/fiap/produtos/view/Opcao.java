package br.com.fiap.produtos.view;

public enum Opcao {
    CADASTRAR_CATEGORIA(1, "Cadastrar Categoria"),
    CADASTRAR_PRODUTO(2, "Cadastrar Produto"),
    ALTERAR_PRODUITO(3, " Alterar Produto"),
    CONSULTAR_PRODUTO_POR_ID(4, "Consultar Produto por ID"),
    CONSULTAR_PRODUTO_POR_CATEGORIA(5, "Consi=ultar Produto por Categoria"),
    ENCERRAR_SISTEMA(6, "Encerrar Sistema");


    Opcao(int id, String nome) {
        this.id = id;
        this.nome = nome;


    }

    int id;
    String  nome;

    public int getId() {
        return id;
    }

    public Opcao setId(int id) {
        this.id = id;
        return this;
    }

    public String getNome() {
        return nome;
    }

    public Opcao setNome(String nome) {
        this.nome = nome;
        return this;
    }

    @Override
    public String toString() {
        return nome.toUpperCase();
    }

}

