public abstract class Funcionario {
    //ATRIBUTOS DE CLASSE
    private String nome;
    private String matricula;
    private double salario;
    private String cargo;

    //MÉTODO MUITO ÚTIL - ABSTRATO
    public abstract double calcularBonus(double salario);

    //SOBRESCRITA DO toString - CONCRETO
    @Override
    public String toString() {
        return "Nome: " + nome + " | Matrícula: " + matricula + " | Salário: " + salario + " | Cargo: " + cargo;
    }

    //CONSTRUTOR
    public Funcionario(String nome, String matricula, double salario, String cargo) {
        this.nome = nome;
        this.matricula = matricula;
        this.salario = salario;
        this.cargo = cargo;
    }

    //GETTERS AND SETTERS
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
}



