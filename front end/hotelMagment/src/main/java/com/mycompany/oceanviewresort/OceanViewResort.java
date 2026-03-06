/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oceanviewresort;


import GUI.ModernLogin;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;

public class OceanViewResort {

    public static void main(String[] args) {

        // Set Look and Feel (FlatLightLaf)
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        // Launch Login Window on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new ModernLogin();
        });
    }
}