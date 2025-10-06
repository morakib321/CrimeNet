
package CrimeNet;

public interface Graph {
	void addSuspect(Suspect suspect);

	void addAssociation(Suspect suspect1, Suspect suspect2);

	void findTopSuspects();

	void detectCriminalGroups();

	void traceConnections();

	boolean checkNetworkConnectivity();

	void displayNetworkStructure();

	Suspect viewSuspectDetails(int id);

	void removeSuspect(int id);

	void removeAssociation(Suspect suspect1, Suspect suspect2);
}