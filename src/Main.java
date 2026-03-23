public class Main {
    public static void main(String[] args){
        Veiculo Veiculo1 = new Veiculo("roberto", "12345");
        Veiculo1.adicionarCombustivel(3000);
        Veiculo1.subtrairCombustivel(2100);

        System.out.println(
                        "nome do passageiro: " + Veiculo1.getPassageiro() +
                        "\nnúmero da placa: " + Veiculo1.getPlaca() +
                        "\nquatidade de combustivel: " + Veiculo1.getCombustivel());

        Veiculo1.setCombustivel(3000);
        System.out.println("\nquatidade de combustivel: " + Veiculo1.getCombustivel());

    }
}