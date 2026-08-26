import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) throws Exception {
        
        String[] options = {"Aluno", "Agenda de Contatos", "Estacionamento", "Mini Banco", "Sair"};
        int escolha;

        do {
            escolha = JOptionPane.showOptionDialog(
                null,
                "Escolha uma opção:",
                "Menu Principal",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]
            );

            switch (escolha) {
                case 0:
                    // Aluno
                    String nome = JOptionPane.showInputDialog("Digite o nome do aluno:");
                    String idade = JOptionPane.showInputDialog("Digite a idade do aluno:");
                    JOptionPane.showMessageDialog(null, "Aluno: " + nome + "\nIdade: " + idade);
                    break;

                case 1:
                    // Agenda de Contatos
                    String contatos = "";
                    for (int i = 0; i < 3; i++) {
                        String contato = JOptionPane.showInputDialog("Digite o contato " + (i + 1) + ":");
                        contatos += contato + "\n";
                    }
                    JOptionPane.showMessageDialog(null, "Contatos:\n" + contatos);
                    break;

                case 2:
                    // Estacionamento
                    String tipoVeiculo = JOptionPane.showInputDialog("Digite o tipo de veículo (Carro/Moto):");
                    double tarifa = tipoVeiculo.equalsIgnoreCase("Carro") ? 20.0 : 10.0;
                    JOptionPane.showMessageDialog(null, "Tarifa para " + tipoVeiculo + ": R$ " + tarifa);
                    break;

                case 3:
                    // Mini Banco
                    double saldo = 1000.0;
                    String[] bancoOptions = {"Saldo", "Depósito", "Saque", "Sair"};
                    int bancoChoice;

                    do {
                        bancoChoice = JOptionPane.showOptionDialog(
                            null,
                            "Escolha uma operação:",
                            "Mini Banco",
                            JOptionPane.DEFAULT_OPTION,
                            JOptionPane.INFORMATION_MESSAGE,
                            null,
                            bancoOptions,
                            bancoOptions[0]
                        );

                        switch (bancoChoice) {
                            case 0:
                                JOptionPane.showMessageDialog(null, "Saldo atual: R$ " + saldo);
                                break;

                            case 1:
                                String deposito = JOptionPane.showInputDialog("Digite o valor do depósito:");
                                saldo += Double.parseDouble(deposito);
                                JOptionPane.showMessageDialog(null, "Depósito realizado com sucesso!");
                                break;

                            case 2:
                                String saque = JOptionPane.showInputDialog("Digite o valor do saque:");
                                double valorSaque = Double.parseDouble(saque);
                                if (valorSaque <= saldo) {
                                    saldo -= valorSaque;
                                    JOptionPane.showMessageDialog(null, "Saque realizado com sucesso!");
                                } else {
                                    JOptionPane.showMessageDialog(null, "Saldo insuficiente!");
                                }
                                break;
                        }
                    } while (bancoChoice != 3);
                    break;
            }
        } while (escolha != 4);

        JOptionPane.showMessageDialog(null, "Programa encerrado.");
    }
}
    

