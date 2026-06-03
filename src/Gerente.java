public class Gerente extends Funcionario{
    private boolean possuiCartaoCorporativo;

    public Gerente(String nome, String matricula, double salario, String cargo, boolean possuiCartaoCorporativo) {
        super(nome, matricula, salario, cargo);
        this.possuiCartaoCorporativo = possuiCartaoCorporativo;
    }

    @Override
    public double calcularBonus(double salario) {
        return salario * 1.5;
    }

    @Override
    public String toString() {
        if(possuiCartaoCorporativo){
            return super.toString() + " | Salário com bônus: " +
                    calcularBonus(getSalario()) + " | Possui cartão corporativo";
        }
        return super.toString() +  " | Salário com bônus: " +
                calcularBonus(getSalario()) + " | Não possui cartão corporativo";
    }

    public boolean isPossuiCartaoCorporativo() {
        return possuiCartaoCorporativo;
    }

    public void setPossuiCartaoCorporativo(boolean possuiCartaoCorporativo) {
        this.possuiCartaoCorporativo = possuiCartaoCorporativo;
    }
}
