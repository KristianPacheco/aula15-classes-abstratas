public class Desenvolvedor extends Funcionario{
    private boolean possuiComputador;

    @Override
    public double calcularBonus(double salario) {
        return salario * 1.2;
    }
    @Override
    public String toString() {
        if(possuiComputador){
            return super.toString() + " | Salário com bônus: " +
                    calcularBonus(getSalario()) + " | Possui Computador";
        }
        return super.toString() + " | Salário com bônus: " +
                calcularBonus(getSalario()) + " | Não possui Computador";
    }

    public Desenvolvedor(String nome, String matricula, double salario, String cargo, boolean possuiComputador) {
        super(nome, matricula, salario, cargo);
        this.possuiComputador = possuiComputador;
    }

    public boolean isPossuiComputador() {
        return possuiComputador;
    }

    public void setPossuiComputador(boolean possuiComputador) {
        this.possuiComputador = possuiComputador;
    }
}
