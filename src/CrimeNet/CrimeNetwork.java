
package CrimeNet;

import org.jgrapht.graph.Multigraph;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.function.Supplier;
import org.jgrapht.Graph;
import org.jgrapht.GraphType;
import org.jgrapht.Graphs;
import org.jgrapht.graph.DefaultEdge;
import org.jgrapht.alg.connectivity.ConnectivityInspector;
import org.jgrapht.alg.shortestpath.*;


public class CrimeNetwork implements Graph, Serializable {
	private static final long serialVersionUID = 2L;

	// When creating an object of CrimeNetwork, a graph will be created...
	// We chose the graph to be of Multigraph type, which allowes for one node to
	// have more than one edge
	// Since a suspect can have more than one connection with different suspects
	Graph<Suspect, DefaultEdge> suspectsGraph = new Multigraph<>(DefaultEdge.class);
	//The keyword "transient" helps Java to understand that there is no need to serialize or save this field in the file
	transient Scanner input = new Scanner(System.in);

	public void addSuspect(Suspect suspect) {
		suspectsGraph.addVertex(suspect);
	}

	public void addAssociation(Suspect suspect1, Suspect suspect2) {
		//Checks if there is already an edge between those two suspects
		if (!suspectsGraph.containsEdge(suspect1, suspect2)) {
			//If not, then it will create an edge between them
		    suspectsGraph.addEdge(suspect1, suspect2);
		    System.out.println("\n\tMessage: association created successfully!\n");
		}
		else {
			System.out.println("\n\tInvalid: those suspects are already associated!\n");
		}
	}

	public void findTopSuspects() {
		// Check if graph is empty
		boolean found = false;
		if (suspectsGraph.vertexSet().isEmpty() && !found) {
			System.out.println("No suspects found in the network.");
			found = true;
		}

		// Initialize variables to track maximum connections and top suspects
		int maxConnections = 0;
		List<Suspect> topSuspects = new ArrayList<>(); // List to store suspects with the highest connections

		// Iterate through all suspects (vertices) in the graph
		for (Suspect suspect : suspectsGraph.vertexSet()) {
			int connections = suspectsGraph.degreeOf(suspect); // The total number of edges connected to the given
																// vertex.

			// If a new maximum is found, reset the top suspects list
			if (connections > maxConnections) {
				maxConnections = connections;
				topSuspects.clear();
				topSuspects.add(suspect);
			}
			// If the suspect has connections equal to the maximum, add them to the list
			else if (connections == maxConnections) {
				topSuspects.add(suspect);
			}
		}

		System.out.println("Highest number of connections: " + maxConnections);

		if (maxConnections != 0) {
			System.out.println("\nThe top suspects are:");
			for (Suspect suspect : topSuspects) {
				System.out.println(
						"ID: " + suspect.getId() + ", Name: " + suspect.getName() + ", Age: " + suspect.getAge());
			}
		}
		else {
			System.out.println("\n\tMessage: no suspects have connections!\n");
		}

		System.out.println("---------------------------------------------------------");
	}

	public void detectCriminalGroups() {
		// The class ConnectivityInspector helps to identify how the suspects in the
		// graph are connected
		// It can check if the verticies (suspects) are directly or indirectly connected
		ConnectivityInspector<Suspect, DefaultEdge> connectivityInspector = new ConnectivityInspector<>(suspectsGraph);

		// Display the groups
		System.out.println("Groups of connected suspects:");
		int noOfGroups = 1;
		// The connectedSets() method return a list of suspects in a list (a list of a
		// list)
		// So the suspectGroup will return a list of suspects connected in a group
		for (Set<Suspect> suspectGroup : connectivityInspector.connectedSets()) {
			System.out.println("\nGroup " + noOfGroups + " suspects");
			System.out.println("---------------------------------------------------------");
			// Here it will go on each suspect and print information about them
			for (Suspect suspect : suspectGroup) {
				System.out.println("ID: " + suspect.getId());
				System.out.println("Name: " + suspect.getName());
				System.out.println("Age: " + suspect.getAge() + "\n");
			}
			noOfGroups++;
		}
		System.out.println("---------------------------------------------------------");
		System.out.println("In total there are " + --noOfGroups + " groups in the Criminal Network");
		System.out.println("---------------------------------------------------------\n");
	}

	public void traceConnections(int suspectId1, int suspectId2) {
		// This method will trace the shortest paths between two suspects
		boolean suspect1Found = false;
		boolean suspect2Found = false;
		Suspect suspect1 = null;
		Suspect suspect2 = null;
		// This will let us go through each vertex (suspect) in the graph
		for (Suspect suspect : suspectsGraph.vertexSet()) {
			// If the first suspect's ID was found in the graph
			if (suspect.getId() == suspectId1) {
				// Then we set the boolean to true
				suspect1Found = true;
				suspect1 = suspect;
			}
			// If the second suspect's ID was found in the graph
			if (suspect.getId() == suspectId2) {
				// Then we set the boolean to true
				suspect2Found = true;
				suspect2 = suspect;
			}
		}

		// If any of the suspect's ID was not found in the graph
		if (!suspect1Found || !suspect2Found) {
			// We print out the message
			System.out.println("\n\t!-- Invalid: one of the suspects is not in the graph--!\n");

		}

		// Otherwise, if both suspects were found
		else {
			DijkstraShortestPath<Suspect, DefaultEdge> dijkstra = new DijkstraShortestPath<>(suspectsGraph);
			var pathFrom1To2 = dijkstra.getPath(suspect1, suspect2);
			if (pathFrom1To2 != null) {
				/*
				 * getVertexList() this method will return a list the path between suspect1 and
				 * suspect2
				 */
				System.out.println(
						"Shortest path between suspect " + suspect1.getName() + " to suspect " + suspect2.getName());
				System.out.println("---------------------------------------------------------\n");

				for (int i = 0; i < pathFrom1To2.getVertexList().size(); i++) {
					System.out.println("ID: " + pathFrom1To2.getVertexList().get(i).getId());
					System.out.println("Name: " + pathFrom1To2.getVertexList().get(i).getName());
					System.out.println("Age: " + pathFrom1To2.getVertexList().get(i).getAge() + "\n");
					if (i < pathFrom1To2.getVertexList().size() - 1)
						System.out.println("""
									|
									V
								""");
				}

			} else {
				System.out.println("\n\t!--Invalid: no paths found--!");
			}

		}
		System.out.println("\n---------------------------------------------------------");

	}

	public void isNetworkConnected() {
		this.input = new Scanner(System.in);
		ConnectivityInspector<Suspect, DefaultEdge> connectivityInspector = new ConnectivityInspector<>(suspectsGraph);
		// The method isConnected() returns true if the graph is fully connected
		// Meaning that there are connections between all the verticies and no isolated
		// groups exist

		if (connectivityInspector.isConnected()) {
			System.out.println("There are no isolated groups, all the suspects are connected together!");
		} else {
			System.out.println("The criminal network has isolated groups!");
			System.out.print("\nDo you want to check the number of groups and their suspects?" + "\n> ");

			char userInput = input.next().toLowerCase().charAt(0);
			switch (userInput) {
			case 'y' -> {
				detectCriminalGroups();
			}
			case 'n' -> {
				break;
			}
			default -> {
				System.out.println("\n\tInvalid: invalid option!\n");
			}

			}
		}
		System.out.println("\n---------------------------------------------------------");

	}

	public void displayNetworkStructure() {

	    // Iterate through all nodes (suspects) in the graph
	    for (Suspect suspect : suspectsGraph.vertexSet()) { // vertexSet() a built-in function imported from JGraphT
	                                                        // which returns all nodes/vertices in the graph
	        // Print the current suspect's name & ID
	        System.out.print("Suspect " + suspect.getName() + " with ID " + suspect.getId() + " is connected to: ");

	        // Use a HashSet to avoid duplicates
	        Set<Suspect> connectedSuspects = new HashSet<>();

	        // Iterate through all edges connected to the current suspect
	        for (DefaultEdge edge : suspectsGraph.edgesOf(suspect)) { // return all the edges that are connected to the
	                                                                  // suspect
	            // Find the other side of the connected node to the mainSuspect (current suspect)
	            Suspect mainSuspect = suspectsGraph.getEdgeSource(edge); // Return the suspect edge (the one we want to
	                                                                     // look at)( المجرم )
	            Suspect otherSuspect = suspectsGraph.getEdgeTarget(edge); // This is the suspect where the edge points
	                                                                      // to. ( المجرمين من الطرف الاخر )

	            // Add the suspect to the set to avoid duplicates
	            if (mainSuspect.equals(suspect)) { // this checks if the mainSuspect is the suspect we are looking for
	                connectedSuspects.add(otherSuspect); // If the current suspect is the source of the edge, add the target suspect
	            } else {
	                connectedSuspects.add(mainSuspect); // If the current suspect is the target of the edge, add the source suspect
	            }
	        }

	        // Print output
	        if (connectedSuspects.isEmpty()) {
	            System.out.println("There are no connections for this suspect");
	        } else {
	            for (Suspect connected : connectedSuspects) {
	                System.out.print(connected.getName() + ", ");
	            }
	        }

	        System.out.println("\n---------------------------------------------------------");
	    }
	}

	public Suspect viewSuspectDetails(int id) {
		// Create a Suspect Object and check is suspect exists
		Suspect suspect = isSuspectExists(id);

		// return a message of suspect is not found
		if (suspect == null) {
			System.out.println("Suspect with ID " + id + " not found.");
			return null;
		}

		// retrieve suspect details
		System.out.println("Suspect Details");
		System.out.println("---------------------------------------------------------");
		System.out.println("ID: " + suspect.getId());
		System.out.println("Name: " + suspect.getName());
		System.out.println("Age: " + suspect.getAge());
		System.out.print("Connections: ");

		// retrieve suspect connections
		for (DefaultEdge edge : suspectsGraph.edgesOf(suspect)) {
			Suspect mainSuspect = suspectsGraph.getEdgeSource(edge);
			Suspect otherSuspect = suspectsGraph.getEdgeTarget(edge);

			// Print output
			if (mainSuspect.equals(suspect)) {// this check if the mainSuspect is the suspect we are looking for
				// If the current suspect is the source of the edge, print the target suspect
				System.out.print(otherSuspect.getName() + ", ");
			} else {
				// If the current suspect is the target of the edge, print the source suspect
				System.out.print(mainSuspect.getName() + ", ");
			}
		}
		System.out.println("\n---------------------------------------------------------");
		return suspect;
	}

	public void removeSuspect(int id) {
		// Check is suspect exists
		Suspect targetSuspect = isSuspectExists(id);

		// If the suspect is not found, print a message and return
		if (targetSuspect == null) {
			System.out.println("Suspect with ID " + id + " not found.");
			return;
		}
		// remove suspect using the removeVertex built in method
		suspectsGraph.removeVertex(targetSuspect);
		// Confirming message
		System.out
				.println("Suspect " + targetSuspect.getName() + " (ID: " + id + ") has been removed from the network.");
	}

	public void removeAssociation(Suspect suspect1, Suspect suspect2) {
		suspectsGraph.removeEdge(suspect1, suspect2);
	}

	public void printNetwork() {
		//Gets the set of verticies (suspects) in the graph
		for (Suspect suspect : suspectsGraph.vertexSet()) {
			//Prints the suspect's name and ID
			System.out.print("\nSuspect " + suspect.getId() + " (" + suspect.getName() + ") -> ");
			//Gets the edges of the suspect
			for (DefaultEdge association : suspectsGraph.edgesOf(suspect)) {
				// Manually finds the opposite vertex
				Suspect sourceSuspect = suspectsGraph.getEdgeSource(association);
				Suspect targetSuspect = suspectsGraph.getEdgeTarget(association);
				//Is the source suspect the same as the current suspect?
				//If true, then the name of the target suspect will be printed
				//If false, it would print the source (currect) suspect
				Suspect opposite = (sourceSuspect.equals(suspect)) ? targetSuspect : sourceSuspect;
				System.out.print(opposite.getName() + ", ");
			}
		}
		
		System.out.println("\n---------------------------------------------------------");

	}

	// verifies if a suspect exists
	public Suspect isSuspectExists(int id) {
		// Iterate over all suspects (vertices) in the graph
		for (Suspect suspect : suspectsGraph.vertexSet()) {
			// If the ID matches, return the suspect
			if (suspect.getId() == id) {
				return suspect;
			}
		}
		// Return null if no suspect with the given ID is found
		return null;
	}

	@Override
	public Object addEdge(Object arg0, Object arg1) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean addEdge(Object arg0, Object arg1, Object arg2) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Object addVertex() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean addVertex(Object arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean containsEdge(Object arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean containsEdge(Object arg0, Object arg1) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean containsVertex(Object arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public int degreeOf(Object arg0) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Set edgeSet() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Set edgesOf(Object arg0) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Set getAllEdges(Object arg0, Object arg1) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getEdge(Object arg0, Object arg1) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getEdgeSource(Object arg0) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Supplier getEdgeSupplier() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Object getEdgeTarget(Object arg0) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public double getEdgeWeight(Object arg0) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public GraphType getType() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Supplier getVertexSupplier() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int inDegreeOf(Object arg0) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Set incomingEdgesOf(Object arg0) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int outDegreeOf(Object arg0) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Set outgoingEdgesOf(Object arg0) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean removeAllEdges(Collection arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Set removeAllEdges(Object arg0, Object arg1) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean removeAllVertices(Collection arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean removeEdge(Object arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Object removeEdge(Object arg0, Object arg1) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean removeVertex(Object arg0) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void setEdgeWeight(Object arg0, double arg1) {
		// TODO Auto-generated method stub

	}

	@Override
	public Set vertexSet() {
		// TODO Auto-generated method stub
		return null;
	}
}
