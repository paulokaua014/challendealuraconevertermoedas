package currencyconverter;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CurrencyConverter {
    private String apiKey;
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/";
    
    // Cache para taxas de câmbio para evitar chamadas de API desnecessárias
    private Map<String, Map<String, Double>> exchangeRateCache = new HashMap<>();
    
    /**
     * Construtor que aceita uma chave de API
     * @param apiKey A chave de API para o ExchangeRate-API
     */
    public CurrencyConverter(String apiKey) {
        this.apiKey = apiKey;
    }
    
    /**
     * Construtor padrão - tentará obter a chave de API da variável de ambiente
     * ou usar a chave de teste fornecida
     */
    public CurrencyConverter() {
        // Primeiro verifica a variável de ambiente
        this.apiKey = System.getenv("EXCHANGE_RATE_API_KEY");
        
        // Se não houver variável de ambiente, usa a chave de teste fornecida
        if (this.apiKey == null || this.apiKey.isEmpty()) {
            this.apiKey = "80e25fa65b471da1394b8136"; // Chave de teste fornecida pelo usuário
        }
    }
    
    /**
     * Setter para chave de API
     * @param apiKey A chave de API para o ExchangeRate-API
     */
    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }
    
    /**
     * Converter valor de uma moeda para outra
     * @param amount O valor a ser convertido
     * @param fromCurrency A moeda de origem (ex: "USD")
     * @param toCurrency A moeda de destino (ex: "EUR")
     * @return O valor convertido
     * @throws Exception Se houver um erro na chamada da API
     */
    public double convert(double amount, String fromCurrency, String toCurrency) throws Exception {
        // Validação simples
        if (amount < 0) {
            throw new IllegalArgumentException("O valor deve ser positivo");
        }
        
        // Verifica se temos taxas de câmbio em cache
        if (exchangeRateCache.containsKey(fromCurrency) && 
            exchangeRateCache.get(fromCurrency).containsKey(toCurrency)) {
            double rate = exchangeRateCache.get(fromCurrency).get(toCurrency);
            return amount * rate;
        }
        
        // Se não tivermos a taxa em cache, busca da API
        double rate = fetchExchangeRate(fromCurrency, toCurrency);
        
        // Armazena a taxa em cache para uso futuro
        exchangeRateCache.computeIfAbsent(fromCurrency, k -> new HashMap<>()).put(toCurrency, rate);
        
        return amount * rate;
    }
    
    /**
     * Buscar taxa de câmbio da API ExchangeRate-API
     * @param fromCurrency A moeda de origem
     * @param toCurrency A moeda de destino
     * @return A taxa de câmbio
     * @throws Exception Se houver um erro na chamada da API
     */
    private double fetchExchangeRate(String fromCurrency, String toCurrency) throws Exception {
        // Validar chave de API
        if (apiKey == null || apiKey.isEmpty()) {
            throw new IllegalStateException("Chave de API ausente. Por favor, configure-a no aplicativo.");
        }
        
        // Para o plano gratuito, precisamos obter as últimas taxas para a moeda base
        String urlStr = BASE_URL + apiKey + "/latest/" + fromCurrency;
        
        URL url = new URL(urlStr);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.connect();
        
        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            throw new RuntimeException("HttpResponseCode: " + responseCode);
        } else {
            StringBuilder inline = new StringBuilder();
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            String line;
            
            while ((line = reader.readLine()) != null) {
                inline.append(line);
            }
            reader.close();
            
            // Análise simples da resposta JSON para extrair a taxa
            String jsonResponse = inline.toString();
            return extractRateFromJson(jsonResponse, toCurrency);
        }
    }
    
    /**
     * Extrair taxa de câmbio da resposta JSON usando regex
     * @param jsonResponse A resposta JSON da API
     * @param toCurrency A moeda de destino
     * @return A taxa de câmbio
     */
    private double extractRateFromJson(String jsonResponse, String toCurrency) {
        // Padrão para corresponder "toCurrency": valor_taxa
        String patternString = "\"" + toCurrency + "\":\\s*([0-9.]+)";
        Pattern pattern = Pattern.compile(patternString);
        Matcher matcher = pattern.matcher(jsonResponse);
        
        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        } else {
            throw new IllegalArgumentException("Moeda " + toCurrency + " não encontrada na resposta");
        }
    }
    
    /**
     * Obter lista de moedas suportadas
     * Em uma implementação real, você pode buscar isso da API
     * Por enquanto, retornamos uma lista comum de moedas
     */
    public String[] getSupportedCurrencies() {
        return new String[] {
            "USD", "EUR", "GBP", "JPY", "AUD", "CAD", "CHF", "CNY", "SEK", "NZD",
            "MXN", "SGD", "HKD", "NOK", "KRW", "TRY", "RUB", "INR", "BRL", "ZAR"
        };
    }
}