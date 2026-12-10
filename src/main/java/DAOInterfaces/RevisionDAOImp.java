package DAOInterfaces;

import java.util.List;

import Modelos.Revision;

public interface RevisionDAOImp {
	Boolean insert(Revision revision);
	Revision encuentraId(int id);
	List<Revision> encuentraTodas();
	Boolean update(Revision revision);
	Boolean delete(Revision revision);
}
