package DAOInterfaces;

import java.sql.SQLException;
import java.util.List;

import Modelos.Revision;

public interface RevisionDAOImp {
	Boolean insert(Revision revision)throws SQLException;
	Revision encuentraId(int id) throws SQLException;
	List<Revision> encuentraTodas()throws SQLException;
	Boolean update(Revision revision)throws SQLException;
	Boolean delete(Revision revision)throws SQLException;
}
