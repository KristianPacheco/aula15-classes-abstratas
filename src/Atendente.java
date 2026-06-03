public class Atendente extends Funcionario{
    private boolean possuiTelefoneCorporativo;

    @Override
    public double calcularBonus(double salario) {
        return salario * 1.1;
    }

    @Override
    public String toString() {
        if(possuiTelefoneCorporativo){
            return super.toString() + " | Salário com bônus: " + calcularBonus(getSalario()) +
                    " | Possui telefone";
        }
        return super.toString() + " | Salário com bônus: " + calcularBonus(getSalario()) +
                " | Não possui telefone";
    }

    public Atendente(String nome, String matricula, double salario, String cargo, boolean possuiTelefoneCorporativo) {
        super(nome, matricula, salario, cargo);
        this.possuiTelefoneCorporativo = possuiTelefoneCorporativo;
    }

    public boolean isPossuiTelefoneCorporativo() {
        return possuiTelefoneCorporativo;
    }

    public void setPossuiTelefoneCorporativo(boolean possuiTelefoneCorporativo) {
        this.possuiTelefoneCorporativo = possuiTelefoneCorporativo;
    }

}
