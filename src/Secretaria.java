public class Secretaria extends Funcionario implements PresencaRegistravel{
    private String turno;

    public Secretaria(String nome,String turno){
        super(nome);
        this.turno = turno;
    }

    public void setTurno(String turno) {this.turno = turno;}
    public String getTurno() {return turno;}

    public void organizarDocumentos(){
        System.out.println(nome+" organizou os documentos.");
    }

    @Override
    public void exibirDados(){
        System.out.println("\nNome: "+nome);
        System.out.println("Turno: "+getTurno());
    }
    @Override
    public void registrarPresenca(){
        System.out.print("\nA(O) Secretaria(o) "+nome);
        System.out.println(" registrou presença.");
    }
}
