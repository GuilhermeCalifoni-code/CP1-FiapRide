package br.com.fiapride.model;

public class veiculos {

    // 1. Atributos Privados (Encapsulamento)
    private String dono;
    private String placa;
    private double gasolina;

    // 2. Construtor (Garante que o veículo já nasça com dono e placa)
    public veiculos(String dono, String placa) {
        this.dono = dono;
        this.placa = placa;
        this.gasolina = 0.0; // Todo carro novo começa com o tanque vazio
    }

    // 3. Getters e Setters (As portas de acesso seguras)
    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getGasolina() {
        return gasolina;
    }

    // 4. Métodos de Comportamento (Os Verbos)
    public void abastecer(double litros) {
        if (litros <= 0) {
            System.out.println("Erro: O valor de abastecimento deve ser maior que zero.");
            return; // Interrompe a execução
        }
        this.gasolina += litros;
        System.out.println("Abastecimento de " + litros + "L realizado com sucesso.");
    }

    public void consumir(double litrosGastos) {
        if (litrosGastos <= 0) {
            System.out.println("Erro: O valor de consumo é inválido.");
            return;
        }
        if (this.gasolina < litrosGastos) {
            System.out.println("Erro: Combustível insuficiente para realizar a viagem!");
            return; // Impede que o carro ande sem gasolina
        }
        this.gasolina -= litrosGastos;
        System.out.println("Viagem realizada. Consumo: " + litrosGastos + "L.");
    }
}

