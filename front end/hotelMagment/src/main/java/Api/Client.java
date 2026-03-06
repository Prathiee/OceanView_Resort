
package Api;



import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import javax.swing.*;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class Client {

    private final ObjectMapper objectMapper;

    public Client() {
        objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    private HttpURLConnection prepareConnection(String urlString, String method) throws IOException {
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod(method);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput("POST".equalsIgnoreCase(method) || "PUT".equalsIgnoreCase(method));
        conn.setConnectTimeout(5000);
        conn.setReadTimeout(5000);
        return conn;
    }

    private String readStream(InputStream is) throws IOException {
        if (is == null) return "";
        try (BufferedReader br = new BufferedReader(new InputStreamReader(is))) {
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
            return sb.toString();
        }
    }

    private void showErrorDialog(String message, String title) {
        SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(null, message, title, JOptionPane.ERROR_MESSAGE));
    }

    public <T> T get(String urlString, Class<T> responseType) {
        try {
            HttpURLConnection conn = prepareConnection(urlString, "GET");
            int status = conn.getResponseCode();
            InputStream is = status >= 400 ? conn.getErrorStream() : conn.getInputStream();
            return objectMapper.readValue(readStream(is), responseType);
        } catch (Exception e) {
            showErrorDialog(e.getMessage(), "Error");
            return null;
        }
    }

    public <T> T post(String urlString, Object body, Class<T> responseType) {
        try {
            HttpURLConnection conn = prepareConnection(urlString, "POST");
            if (body != null) {
                String json = objectMapper.writeValueAsString(body);
                try (OutputStream os = conn.getOutputStream()) {
                    os.write(json.getBytes());
                }
            }
            int status = conn.getResponseCode();
            InputStream is = status >= 400 ? conn.getErrorStream() : conn.getInputStream();
            return objectMapper.readValue(readStream(is), responseType);
        } catch (Exception e) {
            showErrorDialog(e.getMessage(), "Error");
            return null;
        }
    }
    
    public <T> T put(String urlString, Object body, Class<T> responseType) {
    try {
        HttpURLConnection conn = prepareConnection(urlString, "PUT");
        if (body != null) {
            String json = objectMapper.writeValueAsString(body);
            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
            }
        }
        int status = conn.getResponseCode();
        InputStream is = status >= 400 ? conn.getErrorStream() : conn.getInputStream();
        return objectMapper.readValue(readStream(is), responseType);
    } catch (Exception e) {
        showErrorDialog(e.getMessage(), "Error");
        return null;
    }
}
}