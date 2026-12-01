package classes;
public class Piloto extends Pessoa {
    private String breve;
    private Aeronave[] aeronaves = new Aeronave[10];
    private int qtdAeronaves = 0;

    public Piloto() {
        super();
    }

    public Piloto(String nome, String cpf, String breve) {
        super(nome, cpf);
        this.breve = breve;
    }

    public String getBreve() {
        return breve;
    }

    public void setBreve(String breve) {
        this.breve = breve;
    }
    public boolean adicionarAeronave(Aeronave aeronave) {
        if (qtdAeronaves < aeronaves.length) {
            aeronaves[qtdAeronaves] = aeronave;
            qtdAeronaves++;
            return true;
        }
        return false;
    }
}