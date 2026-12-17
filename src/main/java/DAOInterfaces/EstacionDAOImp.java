package DAOInterfaces;

import java.sql.SQLException;
import java.util.List;

import Modelos.Estacion;


public interface EstacionDAOImp {
	Boolean insert(Estacion estacion) throws SQLException;
	Estacion encuentraId(String id) throws SQLException;
	List<Estacion> encuentraTodas() throws SQLException;
	Boolean update(Estacion estacion);
	Boolean delete(Estacion estacion) throws SQLException;
}
