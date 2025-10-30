package entities;
import entities.Pessoa;

public class PessoaJuridica extends Pessoa{
    private int quantidadeFuncionario;

    public PessoaJuridica() {
        super();
    }

    public PessoaJuridica(String nome, Double renda, int quantidadeFuncionario) {
        super(nome, renda);
        this.quantidadeFuncionario = quantidadeFuncionario;
    }

    public int getQuantidadeFuncionario() {
        return quantidadeFuncionario;
    }

    public void setQuantidadeFuncionario(int quantidadeFuncionario) {
        this.quantidadeFuncionario = quantidadeFuncionario;
    }

    @Override
    public Double imposto() {
        if (quantidadeFuncionario > 10) {
            return getRenda() * 0.14;
        }
        else {
            return getRenda() * 0.16;
        }
    }


}
