package model;

public class Funcionario {
//    ATRIBUTOS
    private int idFuncionario;
    private String nomeCompleto;
    private String cpfFuncionario;
    private String genero;
    private String email;
    private double salario;
    private int diasTrabalhados;
    private String numeroCRF;
    private boolean isAdministrador;

//    CONSTRUCTORS
    public Funcionario(String cpfFuncionario, String nomeCompleto, String genero, String email,
                       double salario,int diasTrabalhados, String numerocrf, boolean isAdministrador){
        this.cpfFuncionario = cpfFuncionario;
        this.nomeCompleto = nomeCompleto;
        this.genero = genero;
        this.email =  email;
        this.salario = salario;
        this.diasTrabalhados = diasTrabalhados;
        this.numeroCRF = numerocrf;
        this.isAdministrador = isAdministrador;
    }

    public Funcionario(){
    }

    public Funcionario(int idFuncionario, String cpfFuncionario, String nomeCompleto, String genero, String email,
                       double salario,int diasTrabalhados, String numerocrf, boolean isAdministrador){

        this.idFuncionario = idFuncionario;
        this.cpfFuncionario = cpfFuncionario;
        this.nomeCompleto = nomeCompleto;
        this.genero = genero;
        this.email =  email;
        this.salario = salario;
        this.diasTrabalhados = diasTrabalhados;
        this.numeroCRF = numerocrf;
        this.isAdministrador = isAdministrador;
    }


//    GETTERS E SETTERS
    public int getIdFuncionario() {
        return idFuncionario;
    }

    public void setIdFuncionario(int idFuncionario) {
        this.idFuncionario = idFuncionario;
    }

    public String getNomeCompleto() {
        return nomeCompleto;
    }

    public void setNomeCompleto(String nomecompleto) {
        this.nomeCompleto = nomecompleto;
    }

    public String getCpfFuncionario() {
        return cpfFuncionario;
    }

    public void setCpfFuncionario(String cpf) {
        this.cpfFuncionario = cpf;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public int getDiasTrabalhados() {
        return diasTrabalhados;
    }

    public void setDiasTrabalhados(int diasTrabalhados) {
        this.diasTrabalhados = diasTrabalhados;
    }

    public String getNumerocrf() {
        return numeroCRF;
    }

    public void setNumerocrf(String numerocrf) {
        this.numeroCRF = numerocrf;
    }

    public boolean getIsAdministrador() {
        return isAdministrador;
    }

    public void setIsAdministrador(boolean administrador) {
        isAdministrador = administrador;
    }
}
