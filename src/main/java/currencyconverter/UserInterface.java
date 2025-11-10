package currencyconverter;

import java.util.Scanner;

public class UserInterface {
    private CurrencyConverter converter;
    private Scanner scanner;
    
    public UserInterface() {
        this.converter = new CurrencyConverter();
        this.scanner = new Scanner(System.in);
    }
    
    public void start() {
        System.out.println("=== Conversor de Moedas ===");
        System.out.println("Bem-vindo ao aplicativo Conversor de Moedas!");
        System.out.println("API key configurada automaticamente.");
        System.out.println("Pressione Enter para continuar...");
        scanner.nextLine();
        
        boolean continueRunning = true;
        while (continueRunning) {
            showMenu();
            int choice = getUserChoice();
            
            switch (choice) {
                case 1:
                    performCurrencyConversion();
                    break;
                case 2:
                    showSupportedCurrencies();
                    break;
                case 3:
                    System.out.println("Obrigado por usar o Conversor de Moedas. Até mais!");
                    continueRunning = false;
                    break;
                default:
                    System.out.println("Opção inválida. Por favor, tente novamente.");
            }
            
            if (continueRunning) {
                System.out.println("\nPressione Enter para continuar...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private void showMenu() {
        System.out.println("\n--- Menu Principal ---");
        System.out.println("1. Converter Moeda");
        System.out.println("2. Mostrar Moedas Suportadas");
        System.out.println("3. Sair");
        System.out.print("Por favor, selecione uma opção: ");
    }
    
    private int getUserChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            return choice;
        } catch (NumberFormatException e) {
            return -1; // Entrada inválida
        }
    }
    
    private void performCurrencyConversion() {
        System.out.println("\n--- Conversão de Moeda ---");
        
        // Obter valor
        System.out.print("Digite o valor a ser convertido: ");
        double amount;
        try {
            amount = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido. Por favor, insira um número válido.");
            return;
        }
        
        // Obter moeda de origem
        System.out.print("Digite o código da moeda de origem (ex: USD): ");
        String fromCurrency = scanner.nextLine().trim().toUpperCase();
        
        // Obter moeda de destino
        System.out.print("Digite o código da moeda de destino (ex: BRL): ");
        String toCurrency = scanner.nextLine().trim().toUpperCase();
        
        try {
            double result = converter.convert(amount, fromCurrency, toCurrency);
            System.out.printf("%.2f %s = %.2f %s\n", amount, fromCurrency, result, toCurrency);
        } catch (Exception e) {
            System.out.println("Erro ao realizar a conversão: " + e.getMessage());
            System.out.println("Por favor, verifique os códigos das moedas e sua conexão com a internet.");
        }
    }
    
    private void showSupportedCurrencies() {
        System.out.println("\n--- Moedas Suportadas ---");
        String[] currencies = converter.getSupportedCurrencies();
        for (int i = 0; i < currencies.length; i++) {
            System.out.print(currencies[i]);
            if (i < currencies.length - 1) {
                System.out.print(", ");
            }
            // Nova linha a cada 10 moedas para melhor legibilidade
            if ((i + 1) % 10 == 0) {
                System.out.println();
            }
        }
        System.out.println();
    }
}