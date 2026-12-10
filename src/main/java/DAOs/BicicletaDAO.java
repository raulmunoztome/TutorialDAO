package DAOs;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import DAOInterfaces.BicicletaDAOImp;
import Modelos.Bicicleta;
import Modelos.Estacion;
import Conector.Conector;

public class BicicletaDAO implements BicicletaDAOImp{
	
	public BicicletaDAO() {
		
	}

	@Override
	public Boolean insert(Bicicleta bicicleta) throws SQLException {
		Connection con = Conector.obtenirConnexio();
		String sql = "INSERT INTO bicicletes VALUES (NULL,?,?,?,?,?,?,?)";
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setString(1, bicicleta.getBastidor());
		ps.setInt(2, bicicleta.getFechaFabricacion());
		ps.setString(3, bicicleta.getEstado());
		ps.setDate(4,(Date) bicicleta.getFechaAlta());
		ps.setString(5, bicicleta.getObservaciones());
		ps.setString(6, bicicleta.getEstacion().getIdCodi());
		ps.setInt(7, bicicleta.getKms());
		
		
	}

	@Override
	public Bicicleta encuentraId(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Bicicleta> encuentraTodas() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Boolean update(Bicicleta bicicleta) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Boolean delete(Bicicleta bicicleta) {
		// TODO Auto-generated method stub
		return null;
	}
	private Bicicleta mapeadoBici(ResultSet listado) throws SQLException {
		int codi = listado.getInt("");
		int anyFabrica = listado.getInt("");
		int kms = listado.getInt();
		Date fechaAlta = listado.getDate();
		String estado = listado.getString();
		String bastidor = listado.getString();
		String obsr = listado.getString();
		//PENDIENTE DE HACER LA LLAMADA PARA RECUPERAR LA ESTACION EN SU TABLA
		Estacion estacion;
		
		
	}

}
