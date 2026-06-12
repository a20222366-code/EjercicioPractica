package com.example.ejerciciopractica.Daos;

import com.example.ejerciciopractica.DTOs.ProductoDto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ProductoDao {


    //Planteamos metodo para listar los productos
    public ArrayList<ProductoDto> listarProductos() {

        //Planteamos nuestra lista
        ArrayList<ProductoDto> lista = new ArrayList<>();

        // Consulta SQL:
        //
        // p = tabla producto
        // c = tabla categoria
        // ci = tabla carrito_item

        // stockCalculado: stock original del producto menos la cantidad que ya está reservadaen los carritos.
        // IFNULL(SUM(ci.cantidad),0): Si no existen registros en carrito_item, SUM devolvería NULL. IFNULL lo reemplaza por 0.
        String sql = "SELECT p.id_producto, p.nombre, c.nombre AS categoriaNombre, p.descripcion, p.precio, " +
                "(p.stock - IFNULL(SUM(ci.cantidad),0)) AS stockCalculado " +
                "FROM producto p " +
                "INNER JOIN categoria c ON p.id_categoria = c.id_categoria " +
                "LEFT JOIN carrito_item ci ON p.id_producto = ci.id_producto " +
                "GROUP BY p.id_producto, p.nombre, c.nombre, p.descripcion, p.precio, p.stock";

        //PLanteamos conexion:
        try( Connection conn = DaoConexion.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            ResultSet rs = pstmt.executeQuery();

            while(rs.next()) {
                ProductoDto producto = new ProductoDto();
                producto.setIdProducto(rs.getInt("id_producto"));
                producto.setNombreProducto(rs.getString("nombre"));
                producto.setNombreCategoria(rs.getString("categoriaNombre"));
                producto.setDescripcion(rs.getString("descripcion"));
                producto.setPrecio(rs.getDouble("precio"));
                producto.setStock(rs.getInt("stockCalculado"));


                lista.add(producto);

            }


        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }


    //metodo apra insertar el producto nuevo en la DB
    public void insertarProducto(int idCategoria,
                                 String nombre,
                                 String descripcion,
                                 double precio,
                                 int stock) {

        String sql = "INSERT INTO producto " +
                "(id_categoria, nombre, descripcion, precio, stock) " +
                "VALUES (?, ?, ?, ?, ?)";


        try(Connection conn = DaoConexion.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idCategoria);
            pstmt.setString(2, nombre);
            pstmt.setString(3, descripcion);
            pstmt.setDouble(4, precio);
            pstmt.setInt(5, stock);

            pstmt.executeUpdate();


        }catch (Exception e) {
            e.printStackTrace();
        }






    }











}
