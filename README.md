# Conversor de Moedas

Este é um aplicativo Java que converte moedas usando o serviço ExchangeRate-API.

## Recursos

- Conversão entre diferentes moedas
- Interface de linha de comando amigável
- Cache de taxas de câmbio para melhor desempenho
- Suporte para múltiplas moedas

## Pré-requisitos

- Java 11 ou superior

## Compilando o Aplicativo

Para compilar o aplicativo, execute:

```bash
javac -d target/classes src/main/java/currencyconverter/*.java
```

## Executando o Aplicativo

Para executar o aplicativo, use:

```bash
java -cp target/classes currencyconverter.CurrencyConverterApp
```

Ou crie um arquivo JAR e execute:

```bash
jar cfe target/currency-converter.jar currencyconverter.CurrencyConverterApp -C target/classes .
java -jar target/currency-converter.jar
```

## Uso

1. Ao iniciar o aplicativo, você verá um menu com opções:
   - Converter Moeda: Insira o valor e as moedas para converter
   - Mostrar Moedas Suportadas: Veja uma lista de códigos de moedas suportados
   - Sair: Feche o aplicativo

2. Para converter moedas:
   - Digite o valor que deseja converter
   - Digite o código da moeda de origem (ex: USD)
   - Digite o código da moeda de destino (ex: BRL)

## Configuração da Chave de API

A chave de API já está configurada no aplicativo. Se você quiser usar sua própria chave, pode:

1. Configurar como variável de ambiente:
   - Windows: `set EXCHANGE_RATE_API_KEY=sua_chave_aqui`
   - Linux/Mac: `export EXCHANGE_RATE_API_KEY=sua_chave_aqui`

2. Ou modificar o código na classe CurrencyConverter.java

## Moedas Suportadas

O aplicativo suporta as seguintes moedas:
- USD (Dólar Americano)
- EUR (Euro)
- GBP (Libra Esterlina)
- JPY (Iene Japonês)
- AUD (Dólar Australiano)
- CAD (Dólar Canadense)
- CHF (Franco Suíço)
- CNY (Yuan Chinês)
- SEK (Coroa Sueca)
- NZD (Dólar Neozelandês)
- MXN (Peso Mexicano)
- SGD (Dólar de Singapura)
- HKD (Dólar de Hong Kong)
- NOK (Coroa Norueguesa)
- KRW (Won Sul-Coreano)
- TRY (Lira Turca)
- RUB (Rublo Russo)
- INR (Rúpia Indiana)
- BRL (Real Brasileiro)
- ZAR (Rand Sul-Africano)

## Estrutura do Projeto

```
src/
└── main/
    └── java/
        └── currencyconverter/
            ├── CurrencyConverterApp.java    # Classe principal do aplicativo
            ├── CurrencyConverter.java       # Manipula chamadas de API e conversões
            └── UserInterface.java           # Manipula interações com o usuário
```

## Documentação da API

Para mais informações sobre o ExchangeRate-API, visite:
[https://www.exchangerate-api.com/docs/java-currency-api](https://www.exchangerate-api.com/docs/java-currency-api)