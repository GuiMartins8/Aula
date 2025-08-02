package codando;

import java.time.LocalDate;

class Conta {
    private String descricao;
    private double valor;
    private LocalDate dataVencimento;
    private String tipo;
    private String status;

    public Conta(String descricao, double valor, LocalDate dataVencimento, String tipo, String status) {
        this.descricao = descricao;
        this.valor = valor;
        this.dataVencimento = dataVencimento;
        this.tipo = tipo;
        this.status = status;
    }

    public String getDescricao() { return descricao; }
    public double getValor() { return valor; }
    public LocalDate getDataVencimento() { return dataVencimento; }
    public String getTipo() { return tipo; }
    public String getStatus() { return status; }
}
