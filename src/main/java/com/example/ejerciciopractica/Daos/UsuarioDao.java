package com.example.ejerciciopractica.Daos;

import com.example.ejerciciopractica.Beans.Usuario;

import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UsuarioDao {


    //Creamos un metodo para generar hash
    public String generarHash(String password) {
        try {
            // Crea una instancia del algoritmo SHA-256
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            //Convierte el String de la contraseña a bytes
            byte[] hashBytes = md.digest(password.getBytes());

            StringBuilder sb = new StringBuilder();

            //Recorre cada byte del hash generado
            for (byte b : hashBytes) {
                //Convierte cada byte a formato hexadecimal
                //%02x:
                //%x = hexadecimal
                //02 = siempre 2 caracteres, rellenando con 0 si hace falta
                sb.append(String.format("%02x", b));
            }

            // Devuelve el hash completo como String hexadecimal
            return sb.toString();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }


    //Planteamos un metodo para validar

    public Usuario validar(String email, String password) {



        //Hasheamos la contraseña
        String passwordHash = generarHash(password);


        //Consultamos los datos del usuario
        String sql = "SELECT * FROM usuario WHERE email = ? AND password_hash = ? AND estado = 'ACTIVO'";

        //Realizamos la conexión
        try ( Connection conn = DaoConexion.getConnection(); PreparedStatement sm = conn.prepareStatement(sql)) {
            sm.setString(1, email);
            sm.setString(2, passwordHash);

            //Ejecutamos
            ResultSet rs = sm.executeQuery();


            if (rs.next()) {

                //Creamos usuario y llenamos sus datos
                Usuario usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNombres(rs.getString("nombres"));
                usuario.setApellidos(rs.getString("apellidos"));
                usuario.setEmail(rs.getString("email"));
                usuario.setPasswordHash(rs.getString("password_hash"));
                usuario.setEstado(rs.getString("estado"));

                return usuario;
            }



        }catch (Exception e) {
            e.printStackTrace();
        }
        return null;



    }






}
