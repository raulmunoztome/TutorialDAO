package DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import Conector.Conector;
import DAOInterfaces.EstacionDAOImp;
import Modelos.Estacion;

public class EstacionDAO implements EstacionDAOImp{
	
	private String sql;
	final Connection con = Conector.obtenirConnexio();
	
	public EstacionDAO() {
		
	}

	@Override
	public Boolean insert(Estacion estacion) throws SQLException {
		
		sql = "INSERT into estacions VALUES(?,?)";
		try(PreparedStatement ps = con.prepareStatement(sql)){
		
			ps.setString(1, estacion.getIdCodi());
			ps.setString(2, estacion.getNombres());
			
			int rowsInsert = ps.executeUpdate();
			return (rowsInsert == 1);
			
		}
	}

	@Override
	public Estacion encuentraId(String id) throws SQLException {
		
		sql = "SELECT * FROM estacions e WHERE e.codi_estacio = ?";
		try(PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setString(1, id);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) return toEstacion(rs);
			return null;
			
		}
	}

	@Override
	public List<Estacion> encuentraTodas() throws SQLException {
		
		sql = "SELECT * FROM estacions";
		List<Estacion> estaciones = new ArrayList<>();
		
		try(PreparedStatement ps = con.prepareStatement(sql)){
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				estaciones.add(toEstacion(rs));
			}
			return estaciones;
		}
	}

	@Override
	public Boolean update(Estacion estacion) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Boolean delete(Estacion estacion) throws SQLException {
		
		sql = "DELETE FROM estacions e WHERE e.codi_estacio = ?";
		try(PreparedStatement ps = con.prepareStatement(sql)){
			
			ps.setString(1, estacion.getIdCodi());
			int rowsDeleted = ps.executeUpdate();
			return (rowsDeleted == 1);
			
		}
	}
	
	private Estacion toEstacion(ResultSet elemento) throws SQLException {
		
		String codi = elemento.getString("codi_estacio");
		String nom = elemento.getString("nom");
		
		return new Estacion(codi,nom,new ArrayList<>());
	}
	
}
