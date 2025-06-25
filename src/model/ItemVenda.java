package model;

public class ItemVenda {
//    ATRIBUTOS
    private Medicamento medicamento;
    private int quantidade;
    private double precoUnitario;

//    CONSTRUCTOR
    public ItemVenda(Medicamento medicamento, int quantidade) {
        this.medicamento = medicamento;
        this.quantidade = quantidade;
        this.precoUnitario = medicamento.getPrecoVenda();
    }

    public ItemVenda() {
    }

    public double getSubtotal() {
        return precoUnitario * quantidade;
    }

    // Getters e Setters
    public Medicamento getMedicamento() {
        return medicamento;
    }

    public void setMedicamento(Medicamento medicamento) {
        this.medicamento = medicamento;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }
}

