import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Problem2 {

    // Approach:
    // 1. Establish an HTTP connection using Java's built-in HttpClient to make a GET request 
    //    to the provided CoinGecko REST endpoint. We set the User-Agent header to avoid blocking.
    // 2. We extract the INR value from the raw JSON response using basic string indexing 
    //    methods (indexOf and substring), which avoids needing any external JSON parser dependency.
    // 3. Once isolated, the string is converted to a long value.
    // 4. We then construct the English word representation using the Indian numbering system
    //    (Crores, Lakhs, Thousands, Hundreds). The approach incrementally extracts each rank scale 
    //    from the number sequentially recursively converting chunks less than 1000 into strings.

    public static void main(String[] args) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=usd,inr,eur"))
                    .header("User-Agent", "Mozilla/5.0")
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String json = response.body();
            
            // Extract the 'inr' value from the response
            int inrIndex = json.indexOf("\"inr\":");
            if (inrIndex != -1) {
                int commaIndex = json.indexOf(",", inrIndex);
                if (commaIndex == -1) {
                    commaIndex = json.indexOf("}", inrIndex);
                }
                String inrStr = json.substring(inrIndex + 6, commaIndex);
                long inrValue = (long) Double.parseDouble(inrStr);
                
                System.out.println("Bitcoin rate in INR (Number): " + inrValue);
                System.out.println("In words: " + convertToIndianCurrencyWords(inrValue));
            } else {
                System.out.println("Could not find INR rate in response.");
            }

        } catch (Exception e) {
            System.err.println("Failed to fetch or parse rate: " + e.getMessage());
        }
    }

    private static final String[] units = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten",
            "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
    private static final String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

    // Method to convert number to words as per the Indian numbering system
    public static String convertToIndianCurrencyWords(long n) {
        if (n == 0) {
            return "Zero";
        }
        
        StringBuilder words = new StringBuilder();
        
        if (n >= 10000000) {
            words.append(convertLessThanOneThousand((int)(n / 10000000))).append(" Crore ");
            n %= 10000000;
        }
        
        if (n >= 100000) {
            words.append(convertLessThanOneThousand((int)(n / 100000))).append(" Lakh ");
            n %= 100000;
        }
        
        if (n >= 1000) {
            words.append(convertLessThanOneThousand((int)(n / 1000))).append(" Thousand ");
            n %= 1000;
        }
        
        if (n >= 100) {
            words.append(convertLessThanOneThousand((int)(n / 100))).append(" Hundred ");
            n %= 100;
        }
        
        if (n > 0) {
            if (words.length() > 0) {
                words.append("and ");
            }
            words.append(convertLessThanOneThousand((int)n));
        }
        
        return words.toString().trim();
    }

    // Helper method to convert portions smaller than 1000 to text
    private static String convertLessThanOneThousand(int number) {
        if (number == 0) return "";
        if (number < 20) {
            return units[number];
        }
        if (number < 100) {
            return tens[number / 10] + ((number % 10 != 0) ? " " + units[number % 10] : "");
        }
        return units[number / 100] + " Hundred" + ((number % 100 != 0) ? " " + convertLessThanOneThousand(number % 100) : "");
    }
}
