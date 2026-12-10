package DAOInterfaces;

import java.util.List;

import Modelos.Bicicleta;

public interface BicicletaDAOImp {
	Boolean insert(Bicicleta bicicleta);
	Bicicleta encuentraId(int id);
	List<Bicicleta> encuentraTodas();
	Boolean update(Bicicleta bicicleta);
	Boolean delete(Bicicleta bicicleta);
	
}
