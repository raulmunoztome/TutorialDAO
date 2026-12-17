package DAOs;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import DAOInterfaces.BicicletaDAOImp;
import Modelos.Bicicleta;
import Modelos.Estacion;
import Conector.Conector;

public class BicicletaDAO implements BicicletaDAOImp{
	
	private String sql;
	ResultSet respuesta;
	Connection con = Conector.obtenirConnexio();
	
	public BicicletaDAO() {
		
	}

	@Override
	public Boolean insert(Bicicleta bicicleta) throws SQLException {

		sql = "INSERT INTO bicicletes VALUES (NULL,?,?,?,?,?,?,?)";
		PreparedStatement ps = con.prepareStatement(sql);
		
		ps.setString(1, bicicleta.getBastidor());
		ps.setInt(2, bicicleta.getFechaFabricacion());
		ps.setString(3, bicicleta.getEstado());
		ps.setDate(4,(Date) bicicleta.getFechaAlta());
		ps.setString(5, bicicleta.getObservaciones());
		ps.setString(6, bicicleta.getEstacion().getIdCodi());
		ps.setInt(7, bicicleta.getKms());
		
		int numberRowsInsert = ps.executeUpdate();
		
		return (numberRowsInsert == 0);
	}

	@Override
	public Bicicleta encuentraId(int id) throws SQLException {

		sql = "SELECT * FROM bicicletes b WHERE b.id_bicicleta = ?";
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, id);
		
		respuesta = ps.executeQuery();
		
		if(respuesta.next()) return toBicicleta(respuesta);
		return null;
	}

	@Override
	public List<Bicicleta> encuentraTodas() throws SQLException {

		sql = "SELECT * FROM bicicletes";
		PreparedStatement ps = con.prepareStatement(sql);
		
		respuesta = ps.executeQuery();
		
		if(respuesta.next()) return mapeadoBici(respuesta);
		return null;
	}

	@Override
	public Boolean update(Bicicleta bicicleta) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Boolean delete(Bicicleta bicicleta) throws SQLException {
		sql = "DELETE FROM bicicletes b WHERE b.id_bicicleta = ?";
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setInt(1, bicicleta.getIdCodi());
		
		int numDeletes = ps.executeUpdate();
		
		return (numDeletes == 1);
		
		
	}
	private List<Bicicleta> mapeadoBici(ResultSet listado) throws SQLException {
		
		List<Bicicleta> listaFinal = new ArrayList<>();
		
		while(listado.next()) {
			listaFinal.add(toBicicleta(listado));
		}
		
		return listaFinal;	
		
	}
	private Bicicleta toBicicleta(ResultSet lista) throws SQLException {
		
		int codi = lista.getInt("id_bicicleta");
		int anyFabrica = lista.getInt("any_fabricacio");
		int kms = lista.getInt("quilometres");
		Date fechaAlta = lista.getDate("data_alta");
		String estado = lista.getString("estat_operatiu");
		String bastidor = lista.getString("numero_bastidor");
		String obsr = lista.getString("observacions");
		//PENDIENTE DE HACER LA LLAMADA PARA RECUPERAR LA ESTACION EN SU TABLA
		Estacion estacion;
		
		return new Bicicleta(anyFabrica,estacion,fechaAlta,estado,bastidor,obsr,kms);
		
	}

}
