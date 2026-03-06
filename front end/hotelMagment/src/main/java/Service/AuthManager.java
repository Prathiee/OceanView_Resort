/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

// AuthManager.java

import Api.ApiResponse;
import Api.AuthContext;
import DTO.ForgotPasswordDTO;
import DTO.LoginDTO;
import DTO.LoginResponseDTO;
import DTO.UserDTO;


public class AuthManager {

    private final AuthService authService = new AuthService();

    // ===== LOGIN =====
    public LoginResponseDTO doLogin(String email, String password) {
        try {
            System.out.println("[DEBUG] Attempting login with email: '" + email + "'");

            LoginDTO dto = new LoginDTO(email, password);
            ApiResponse<LoginResponseDTO> response = authService.doLogin(dto);

            if (response.getData() != null) {
                System.out.println("[DEBUG] Login Response: Name=" + response.getData().getName() +
                        ", Role=" + response.getData().getRole());
            }

            if (response.getStatus() == 200 && response.getData() != null) {
                return response.getData();
            }

        } catch (Exception e) {
            // Already handled by AuthService dialogs
            System.out.println("[ERROR] Exception during login: " + e.getMessage());
        }
        return null;
    }

    // ===== SIGNUP =====
    public String doSignup(UserDTO user) {
        try {
            System.out.println("[DEBUG] Signing up with email: " + user.getEmail());
            ApiResponse<String> response = authService.doSignup(user);
            return response.getMessage();
        } catch (Exception e) {
            return "Oops! Something went wrong during signup: " + e.getMessage();
        }
    }

    
}