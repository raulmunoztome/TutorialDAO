package DAOInterfaces;

import java.util.List;

import Modelos.Estacion;


public interface EstacionDAOImp {
	Boolean insert(Estacion estacion);
	Estacion encuentraId(int id);
	List<Estacion> encuentraTodas();
	Boolean update(Estacion estacion);
	Boolean delete(Estacion estacion);
}
