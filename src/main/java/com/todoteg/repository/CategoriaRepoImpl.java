package com.todoteg.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.sql.DataSource;

import com.todoteg.models.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.todoteg.models.Categoria;
@Repository
public class CategoriaRepoImpl implements ICategoriaRepo{

	@Autowired
    private DataSource dataSource;
	
	@Override
	public List<Categoria> findAll() {
		String sql = "SELECT * FROM tbl_categoria ORDER BY id DESC";
		List<Categoria> categorias = new ArrayList<>();
		
		try(
				Connection conn = dataSource.getConnection();
				PreparedStatement statement = conn.prepareStatement(sql);
				ResultSet rs = statement.executeQuery();
			){
			
			while(rs.next()) {
				Categoria categoria = new Categoria();
				categoria.setId(rs.getLong("id"));
				categoria.setNombre(rs.getString("nombre"));
		        
				categorias.add(categoria);
			}
			
		}catch(SQLException e) {
			throw new RuntimeException("Error al obtener categorias: " + e.getMessage(), e);
		}
		
		return categorias;
	}

    @Override
    public Categoria findByName(String nombre) {
        String sql = "SELECT * FROM tbl_categoria WHERE LOWER(nombre) = LOWER(?) ORDER BY id DESC";;

        try(Connection conn = dataSource.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql)) {

            statement.setString(1, nombre);

            try(ResultSet rs = statement.executeQuery()) {
                while(rs.next()) {
                    Categoria categoria = new Categoria();
                    categoria.setId(rs.getLong("id"));
                    categoria.setNombre(rs.getString("nombre"));
                    return categoria;
                }
            }

        } catch(SQLException e) {
            throw new RuntimeException("Error al buscar productos por nombre: " + e.getMessage(), e);
        }

        return null;
    }

	@Override
	public Optional<Categoria> findById(Long id) {
		String sql = "SELECT * FROM tbl_categoria WHERE id=?";
		
		try(
				Connection conn = dataSource.getConnection();
				PreparedStatement statement = conn.prepareStatement(sql);
			){
			
			statement.setLong(1, id);
			
			try(ResultSet rs=statement.executeQuery()){
				if(rs.next()) {
					Categoria categoria = new Categoria();
					categoria.setId(rs.getLong("id"));
					categoria.setNombre(rs.getString("nombre"));
			        
					return Optional.of(categoria);
				}
			}
			
		}catch(SQLException e) {
			throw new RuntimeException("Error al obtener categoria por ID: " + e.getMessage(), e);
		}
		return Optional.empty();
	}

	@Override
	public Categoria save(Categoria categoria) {
		String sql = "INSERT INTO tbl_categoria"
				+ "(nombre)"
				+ "VALUES(?)";
		
		try(
				Connection conn = dataSource.getConnection();
				PreparedStatement statement = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)
			){
			statement.setString(1, categoria.getNombre());
			
			int filasAfectadas = statement.executeUpdate();
			
			if(filasAfectadas > 0) {
				try(ResultSet generatedKeys = statement.getGeneratedKeys()){
					if(generatedKeys.next()) {
						categoria.setId(generatedKeys.getLong(1));
					}
				}
			}
			return categoria;
		}catch(SQLException e) {
			throw new RuntimeException("Error al crear categoria: " + e.getMessage(), e);
		}
		
	}

	@Override
	public boolean update(Categoria categoria) {
		String sql = "UPDATE tbl_categoria SET nombre=? WHERE id= ?";
		
		try(Connection conn = dataSource.getConnection();
			PreparedStatement statement = conn.prepareStatement(sql);
			){
			
			statement.setString(1, categoria.getNombre());
			statement.setLong(6, categoria.getId());
			
			int filasAfectadas = statement.executeUpdate();
			
			return filasAfectadas > 0;
			
		}catch(SQLException e) {
			throw new RuntimeException("Error al actualizar categoria: " + e.getMessage(), e);
		}
	}

	@Override
	public boolean deleteById(Long id) {
		String sql = "DELETE FROM tbl_categoria WHERE id=?";
		try(Connection conn = dataSource.getConnection();
			PreparedStatement statement = conn.prepareStatement(sql)){
			
			statement.setLong(1, id);
			int filasAfectadas = statement.executeUpdate();
			
			return filasAfectadas > 0;
			
		}catch(SQLException e) {
			throw new RuntimeException("Error al eliminar categoria: " + e.getMessage(), e);
		}
	}
	
    @Override
    public List<Categoria> findByProductoId(Long productoId) {
        String sql = "SELECT c.* FROM tbl_categoria c " +
                    "INNER JOIN tbl_producto_categoria pc ON c.id = pc.id_categoria " +
                    "WHERE pc.id_producto = ?";
        List<Categoria> categorias = new ArrayList<>();
        
        try(Connection conn = dataSource.getConnection();
            PreparedStatement statement = conn.prepareStatement(sql)) {
            
            statement.setLong(1, productoId);
            
            try(ResultSet rs = statement.executeQuery()) {
                while(rs.next()) {
                    Categoria categoria = new Categoria();
                    categoria.setId(rs.getLong("id"));
                    categoria.setNombre(rs.getString("nombre"));
                    categorias.add(categoria);
                }
            }
            
        } catch(SQLException e) {
            throw new RuntimeException("Error al obtener categorías por producto: " + e.getMessage(), e);
        }
        
        return categorias;
    }

}
