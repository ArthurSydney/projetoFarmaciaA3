package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Venda {
//    ATRIBUTOS
    private int idVenda;
    private LocalDate dataVenda;
    private List<ItemVenda> itens;
    private double valorTotal;
    private String itensResumo;

//    CONSTRUCTOR
    public Venda(double valorTotal) {
        this.dataVenda = LocalDate.now();
        this.itens = new ArrayList<>();
        this.valorTotal = valorTotal;
        }

    public Venda() {
        this.itens = new ArrayList<>();
    }

    public Venda(int idVenda, LocalDate dataVenda, String itens, double valorTotal) {
        this.idVenda = idVenda;
        this.dataVenda = dataVenda;
        this.itens = new ArrayList<>();
        this.valorTotal = valorTotal;

        if (itens != null && !itens.isEmpty()) {
            String[] itensArray = itens.split(";");

            for (String item : itensArray) {
                String[] partes = item.split("-");
                String nomeMedicamento = partes[0];
                int quantidade = Integer.parseInt(partes[1]);

                Medicamento m = new Medicamento();
                m.setNomeComercial(nomeMedicamento);

                ItemVenda itemVenda = new ItemVenda(m, quantidade);
                this.itens.add(itemVenda);
            }
        }
    }

    //    METODO
    public void adicionarItem(ItemVenda item) {
        itens.add(item);
        valorTotal += item.getSubtotal();
    }

//        GETTERS E SETTERS

    public String getItensResumo() {
        return itensResumo;
    }

    public void setItensResumo(String itensResumo) {
        this.itensResumo = itensResumo;
    }

    public int getIdVenda() { return idVenda; }

    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public LocalDate getDataVenda() { return dataVenda; }

    public void setDataVenda(LocalDate dataVenda) {
        this.dataVenda = dataVenda;
    }

    public List<ItemVenda> getItens() { return itens; }

    public void setItens(List<ItemVenda> itens) {
        this.itens = itens;
    }

    public double getTotal() { return valorTotal; }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
}


