/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Usuario
 */
public class Cliente {

    Connection _conexion = null;

    private String nit;
    private String nombre;
    private String direccion;
    private String telefonos;
    private String correoElectronico;
    private String contacto;

    /**
     * @return the nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * @param nombre the nombre to set
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * @return the direccion
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * @param direccion the direccion to set
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * @return the telefonos
     */
    public String getTelefonos() {
        return telefonos;
    }

    /**
     * @param telefonos the telefonos to set
     */
    public void setTelefonos(String telefonos) {
        this.telefonos = telefonos;
    }

    /**
     * @return the correoElectronico
     */
    public String getCorreoElectronico() {
        return correoElectronico;
    }

    /**
     * @param correoElectronico the correoElectronico to set
     */
    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    /**
     * @return the nit
     */
    public String getNit() {
        return nit;
    }

    /**
     * @param nit the nit to set
     */
    public void setNit(String nit) {
        this.nit = nit;
    }

    /**
     * @return the contacto
     */
    public String getContacto() {
        return contacto;
    }

    /**
     * @param contacto the contacto to set
     */
    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    private void Conectar() {
        try {
            String conexionString = "jdbc:mysql://localhost/laboratorio?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=GMT-6&useSSL=false";
            String driverName = "com.mysql.cj.jdbc.Driver";
            Class.forName(driverName).newInstance();
            _conexion = DriverManager.getConnection(conexionString, "jorge", "Admin.123");
        } catch (Exception ex) {
            try {
                _conexion.close();
            } catch (SQLException ex1) {
                Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex1);
            }
            System.out.println(ex.getMessage());
        }
    }

    public boolean CrearCliente() {
        Conectar();
        try {
            Statement st = (Statement) _conexion.createStatement();
            st.execute("insert into clientes (nit,nombre,direccion,telefonos,correoelectronico,contacto)\n"
                    + "values ('" + getNit() + "','" + getNombre() + "','" + getDireccion() + "','" + getTelefonos() + "','" + getCorreoElectronico() + "','" + getContacto() + "')");
        } catch (Exception ex) {
            String x = ex.getMessage();
            return false;
        } finally {
            try {
                _conexion.close();
            } catch (SQLException ex) {
                Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return true;
    }

    public boolean ActualizarCliente(String nit) {
        Conectar();
        try {
            Statement st = (Statement) _conexion.createStatement();
            st.execute("update clientes\n"
                    + "set nit='" + getNit() + "', nombre='" + getNombre() + "', direccion='" + getDireccion() + "', telefonos='" + getTelefonos() + "',correoelectronico='" + getCorreoElectronico() + "',contacto='" + getContacto() + "'\n"
                    + "where nit='" + nit + "'");
        } catch (Exception ex) {
            String x = ex.getMessage();
            return false;
        } finally {
            try {
                _conexion.close();
            } catch (SQLException ex) {
                Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return true;
    }

    public void ObtenerClientes(DefaultTableModel modelo) {
        try {
            Conectar();
            Statement st = (Statement) _conexion.createStatement();
            ResultSet rs = st.executeQuery("select * from clientes");
            while (rs.next()) {
                Vector cliente = new Vector();
                cliente.addElement(rs.getString("nit"));
                cliente.addElement(rs.getString("nombre"));
                cliente.addElement(rs.getString("direccion"));
                cliente.addElement(rs.getString("telefonos"));
                cliente.addElement(rs.getString("correoelectronico"));
                cliente.addElement(rs.getString("contacto"));
                modelo.addRow(cliente);
            }
            rs.close();
        } catch (SQLException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                _conexion.close();
            } catch (SQLException ex) {
                Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

    }

    public boolean EliminarCliente(String nit) {
        Conectar();
        try {
            Statement st = _conexion.createStatement();
            st.execute("delete from clientes where nit='" + nit + "'");
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
            return false;
        } finally {
            try {
                _conexion.close();
            } catch (SQLException ex) {
                Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return true;
    }

    public boolean buscar(String filtro) {
        boolean encontro=false;
        try {
            Conectar();
            Statement st = (Statement) _conexion.createStatement();
            ResultSet rs = st.executeQuery("select * from clientes where nit='"+filtro+"'\n"
                    + "or nombre='"+filtro+"' or contacto='"+filtro+"'");
            if (rs.next()) {
                setNit(rs.getString("nit"));
                setNombre(rs.getString("nombre"));
                setDireccion(rs.getString("direccion"));
                setTelefonos(rs.getString("telefonos"));
                setCorreoElectronico(rs.getString("correoelectronico"));
                setContacto(rs.getString("contacto"));
                encontro=true;
            }
            rs.close();
        } catch (SQLException ex) {
            Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                _conexion.close();
            } catch (SQLException ex) {
                Logger.getLogger(Cliente.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return encontro;
    }
}
