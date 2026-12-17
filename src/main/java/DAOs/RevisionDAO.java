package DAOs;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import Conector.Conector;
import DAOInterfaces.RevisionDAOImp;
import Modelos.Revision;

public class RevisionDAO implements RevisionDAOImp{
	
	private String sql;
	ResultSet respuesta;
	static Connection con = Conector.obtenirConnexio();
	
	public RevisionDAO() {
		
	}

	@Override
	public Boolean insert(Revision revision) throws SQLException{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Revision encuentraId(int id) throws SQLException{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Revision> encuentraTodas() throws SQLException{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Boolean update(Revision revision) throws SQLException{
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Boolean delete(Revision revision) throws SQLException{
		// TODO Auto-generated method stub
		return null;
	}

}
