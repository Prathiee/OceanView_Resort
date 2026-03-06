/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

/**
 *
 * @author sznah
 */
import Api.ApiConfig;
import Api.ApiResponse;
import Api.AuthContext;
import DTO.ForgotPasswordDTO;
import DTO.LoginDTO;
import DTO.LoginResponseDTO;
import DTO.UserDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.*;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class AuthService {

    private static final String BASE_URL = ApiConfig.BASE_URL + "/auth";
    private final ObjectMapper mapper;

    public AuthService() {
        mapper = new ObjectMapper();
        mapper.findAndRegisterModules(); // Support JavaTimeModule
    }

    // ===== Login =====
    public ApiResponse<LoginResponseDTO> doLogin(LoginDTO loginRequest) {
        return postToServer("/login", loginRequest, LoginResponseDTO.class);
    }

    // ===== Signup =====
    public ApiResponse<String> doSignup(UserDTO userRequest) {
        return postToServer("/signup", userRequest, String.class);
    }

   

    /**
     * Generic POST helper
     */
    private <T> ApiResponse<T> postToServer(String endpoint, Object requestObject, Class<T> responseType) {
        try {
            URL url = new URL(BASE_URL + endpoint);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            // Send JSON
            String json = mapper.writeValueAsString(requestObject);
            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
                os.flush();
            }

            // Read response
            InputStream is = conn.getResponseCode() >= 400 ? conn.getErrorStream() : conn.getInputStream();
            return mapper.readValue(
                    is,
                    mapper.getTypeFactory().constructParametricType(ApiResponse.class, responseType)
            );

        } catch (ConnectException | SocketTimeoutException ex) {
            SwingUtilities.invokeLater(() ->
                    JOptionPane.showMessageDialog(null,
                            "Oops! The server is not responding. Please check your connection and try again.",
                            "Connection Error",
                            JOptionPane.ERROR_MESSAGE)
            );
            return new ApiResponse<>(503, "Server not responding", null);

        } catch (Exception ex) {
            SwingUtilities.invokeLater(() ->
                    JOptionPane.showMessageDialog(null,
                            "Uh-oh! Something went wrong: " + ex.getMessage(),
                            "Error",
                            JOptionPane.ERROR_MESSAGE)
            );
            return new ApiResponse<>(500, "Unexpected problem occurred", null);
        }
    }
}