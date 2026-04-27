public class Terceirizado implements PresencaRegistravel{
    private String nome;

    public Terceirizado(String nome){
        this.nome = nome;
    }

    public void setNome(String nome) {this.nome = nome;}
    public String getNome() {return nome;}

    public void executarServico(){
        System.out.println(getNome()+" fez seu serviço.");
    }

    @Override
    public void registrarPresenca() {
        System.out.print("\nO(A) Terceirizado(a) "+getNome());
        System.out.println(" registrou presença.");
    }
}
