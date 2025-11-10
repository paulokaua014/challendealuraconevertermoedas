#!/bin/bash
echo "=========================================="
echo "Bem-vindo ao Conversor de Moedas"
echo "=========================================="
echo ""
echo "Certifique-se de ter definido a variável de ambiente EXCHANGE_RATE_API_KEY"
echo "com sua chave de API do ExchangeRate-API."
echo ""
echo "Exemplo:"
echo "export EXCHANGE_RATE_API_KEY=sua_chave_aqui"
echo ""
echo "Pressione ENTER para iniciar o aplicativo..."
read
java -jar target/currency-converter.jar
echo ""
echo "Pressione ENTER para sair..."
read