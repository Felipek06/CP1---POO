public class Veiculo {
    private String passageiro;
    private String placa;
    private double combustivel; // Usando tipo primitivo

    public Veiculo(String passageiro, String placa) {
        this.passageiro = passageiro;
        this.placa = placa;
        this.combustivel = 0.0; // Inicializa direto em zero
    }

    public void adicionarCombustivel(double adicao) {
        if (adicao <= 0) {
            System.out.println("Erro: A adição de combustível deve ser maior que 0.");
            return;
        }
        this.combustivel += adicao;
        System.out.println("Adicionado: " + adicao + ". Volume atual: " + combustivel);
    }

    public void subtrairCombustivel(double subtracao) {
        if (subtracao <= 0) {
            System.out.println("Erro: A subtração deve ser maior que 0.");
            return;
        }

        if (this.combustivel < subtracao) {
            System.out.println("Erro: Combustível insuficiente! Saldo atual: " + combustivel);
            return;
        }

        this.combustivel -= subtracao;
        System.out.println("Subtraído: " + subtracao + ". Volume atual: " + combustivel);
    }

    //Getters
    public String getPassageiro() { return passageiro; }
    public String getPlaca() { return placa; }
    public double getCombustivel() { return combustivel; }

    //Setter
    public void setCombustivel(double valor) {
        if (valor < 0) {
            System.out.println("Erro: O combustível não pode ser negativo. Definindo como 0.");
            this.combustivel = 0;
        } else {
            this.combustivel = valor;
        }
    }
}