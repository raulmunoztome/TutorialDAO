package DAOInterfaces;

import java.sql.SQLException;
import java.util.List;

import Modelos.Bicicleta;

public interface BicicletaDAOImp {
	Boolean insert(Bicicleta bicicleta) throws SQLException;
	Bicicleta encuentraId(int id) throws SQLException;
	List<Bicicleta> encuentraTodas() throws SQLException;
	Boolean update(Bicicleta bicicleta);
	Boolean delete(Bicicleta bicicleta) throws SQLException;
	
}
