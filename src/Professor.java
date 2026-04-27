public class Professor extends Funcionario implements PresencaRegistravel{
    private String disciplina;

    public Professor(String nome,String disciplina){
        super(nome);
        this.disciplina = disciplina;
    }

    public void setDisciplina(String disciplina) {this.disciplina = disciplina;}
    public String getDisciplina() {return disciplina;}

    public void lecionar(){
        System.out.println(nome+" lecionou a disciplina de "+getDisciplina());
    }

    @Override
    public void exibirDados(){
        System.out.println("\nNome: "+nome);
        System.out.println("Disciplina: "+getDisciplina());
    }
    @Override
    public void registrarPresenca(){
        System.out.print("\nO(A) Professor(a) "+nome);
        System.out.println(" registrou presença.");
    }
}
