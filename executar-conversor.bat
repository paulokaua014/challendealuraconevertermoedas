@echo off
echo ==========================================
echo Bem-vindo ao Conversor de Moedas
echo ==========================================
echo.
echo Certifique-se de ter definido a variável de ambiente EXCHANGE_RATE_API_KEY
echo com sua chave de API do ExchangeRate-API.
echo.
echo Exemplo:
echo set EXCHANGE_RATE_API_KEY=sua_chave_aqui
echo.
echo Pressione qualquer tecla para iniciar o aplicativo...
pause >nul
java -jar target/currency-converter.jar
echo.
echo Pressione qualquer tecla para sair...
pause >nul