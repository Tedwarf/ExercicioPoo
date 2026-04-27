public class Diretor extends Funcionario{
    private String setor;

    public Diretor(String nome,String setor){
        super(nome);
        this.setor = setor;
    }
    public void setSetor(String setor) {this.setor = setor;}
    public String getSetor() {return setor;}

    public void tomarDecisao(){
        System.out.println(nome+" tomou uma decisão");
    }

    @Override
    public void exibirDados(){
        System.out.println("\nNome: "+nome);
        System.out.println("Setor: "+getSetor());
    }
}
