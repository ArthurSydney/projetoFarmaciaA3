package model;

import java.time.LocalDate;

public class Medicamento {
//    ATRIBUTOS
    private int idMedicamento;
    private String nomeComercial;
    private String principioAtivo;
    private String fabricante;
    private String formato;
    private String tarja;
    private String numeroLote;
    private double valorCusto;
    private double precoVenda;
    private int quantidadeEstoque;
    private int estoqueMinimo;
    private LocalDate dataValidade;


    // CONSTRUCTOR
    public Medicamento(String nomeComercial, String principioAtivo, String fabricante, String formato,
                       String tarja, String numeroLote, double valorCusto, double precoVenda,
                       int quantidadeEstoque, int estoqueMinimo, LocalDate dataValidade) {
        this.nomeComercial = nomeComercial;
        this.principioAtivo = principioAtivo;
        this.fabricante = fabricante;
        this.formato = formato;
        this.tarja = tarja;
        this.numeroLote = numeroLote;
        this.valorCusto = valorCusto;
        this.precoVenda = precoVenda;
        this.quantidadeEstoque = quantidadeEstoque;
        this.estoqueMinimo = estoqueMinimo;
        this.dataValidade = dataValidade;
    }

    public Medicamento() {
    }

    public Medicamento(int idMedicamento, String nomeComercial, String principioAtivo,
                       String fabricante, String formato, String tarja, String numeroLote,
                       double valorCusto, double precoVenda, int quantidadeEstoque,
                       int estoqueMinimo, LocalDate dataValidade) {
        this.idMedicamento = idMedicamento;
        this.nomeComercial = nomeComercial;
        this.principioAtivo = principioAtivo;
        this.fabricante = fabricante;
        this.formato = formato;
        this.tarja = tarja;
        this.numeroLote = numeroLote;
        this.valorCusto = valorCusto;
        this.precoVenda = precoVenda;
        this.quantidadeEstoque = quantidadeEstoque;
        this.estoqueMinimo = estoqueMinimo;
        this.dataValidade = dataValidade;
    }

    // GETTERS e SETTERS
    public int getIdMedicamento(){
        return idMedicamento;
    }

    public void setIdMedicamento(int idMedicamento) {
        this.idMedicamento = idMedicamento;
    }

    public String getNomeComercial() {
        return nomeComercial;
    }

    public void setNomeComercial(String nomeComercial) {
        this.nomeComercial = nomeComercial;
    }

    public String getPrincipioAtivo() {
        return principioAtivo;
    }

    public void setPrincipioAtivo(String principioAtivo) {
        this.principioAtivo = principioAtivo;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public String getTarja() {
        return tarja;
    }

    public void setTarja(String tarja) {
        this.tarja = tarja;
    }

    public String getNumeroLote() {
        return numeroLote;
    }

    public void setNumeroLote(String numeroLote) {
        this.numeroLote = numeroLote;
    }

    public double getValorCusto() {
        return valorCusto;
    }

    public void setValorCusto(double valorCusto) {
        this.valorCusto = valorCusto;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(double precoVenda) {
        this.precoVenda = precoVenda;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public void setEstoqueMinimo(int estoqueMinimo) {
        this.estoqueMinimo = estoqueMinimo;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade) {
        this.dataValidade = dataValidade;
    }
}
