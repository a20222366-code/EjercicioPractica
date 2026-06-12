package com.example.ejerciciopractica.Daos;

import com.example.ejerciciopractica.DTOs.CarritoDto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class CarritoDao {

    //Metodo para agregar productos
    public void agregarProducto(int idUsuario, int idProducto){
        String sql = "INSERT INTO carrito_item (id_usuario, id_producto, cantidad) " +
                "VALUES (?, ?, 1)";

        try(Connection conn = DaoConexion.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setInt(1, idUsuario);
            pstmt.setInt(2, idProducto);

            pstmt.executeUpdate();


        }catch (Exception e) {
            e.printStackTrace();
        }

    }


    //Metodo para listar los productos en el carrito
    public ArrayList<CarritoDto> listarCarrito(int idUsuario){

        ArrayList<CarritoDto> lista = new ArrayList<>();


        // Consulta SQL:
        //
        // ci = carrito_item
        // p = producto
        // u = usuario
        //
        // Obtiene:
        // - id del item del carrito
        // - id del producto
        // - nombre del producto
        // - nombre del usuario
        // - precio unitario
        // - cantidad agregada
        // - subtotal (precio × cantidad)
        String sql = "SELECT ci.id_item, " +
                "p.id_producto, " +
                "p.nombre AS nombreProducto, " +
                "u.nombres AS nombreUsuario, " +
                "p.precio AS precioUnit, " +
                "ci.cantidad, " +
                "(p.precio * ci.cantidad) AS subtotal " +
                "FROM carrito_item ci " +
                "INNER JOIN producto p ON ci.id_producto = p.id_producto " +
                "INNER JOIN usuario u ON ci.id_usuario = u.id_usuario " +
                "WHERE ci.id_usuario = ?";

        try(Connection conn = DaoConexion.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)){

            pstmt.setInt(1, idUsuario);

            ResultSet rs = pstmt.executeQuery();

            while(rs.next()){

                CarritoDto item = new CarritoDto();

                item.setIdItem(rs.getInt("id_item"));
                item.setIdProducto(rs.getInt("id_producto"));
                item.setNombreProducto(rs.getString("nombreProducto"));
                item.setNombreUsuario(rs.getString("nombreUsuario"));
                item.setPrecioUnit(rs.getDouble("precioUnit"));
                item.setCantidad(rs.getInt("cantidad"));
                item.setSubtotal(rs.getDouble("subtotal"));

                lista.add(item);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return lista;
    }





}
