/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.agenda;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author aandr
 */
public class conexion {
 public static Connection conectar() {
        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/barberia",
                "root",
                "Admin1234"
            );
            return con;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
