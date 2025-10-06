
package CrimeNet;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.*;

public class CrimeNetTest {
	// The keyword "transient" helps Java to understand that there is no need to
	// serialize or save this field in the file
	static transient Scanner input = new Scanner(System.in);
	static CrimeNetwork crimeNetwork = new CrimeNetwork();
	static Map<Integer, Suspect> allSuspects = new HashMap<>();
	// Creating a name of the file where the extension of it is .ser
	static final String FILE_NAME = "CrimeNetworkFile.ser";

	public static void main(String[] args) {
		loadData();
		System.out.println("""
				\nWelcome Mr. Investigator to the Crime Network!
				---------------------------------------------------------
				""");
		while (true) {

			System.out.print("""
					\nChoose what you want to do
					---------------------------------------------------------
					(A) Add a Suspect
					(B) Add an Association Between Two Suspects
					(C) Find Top Suspect
					(D) Detect Criminal Groups
					(E) Trace Connectiones Between Two Suspects
					(F) Check The Criminal Network Connectivity
					(G) Display The Crime Network Structure
					(H) View Suspect Details
					(I) Remove a Suspect
					(J) Remove an Association Between Two Suspects
					(K) Print The Crime Network
					(X) Exit The System
					Select:
					> """);
			char userInput = input.next().toUpperCase().charAt(0);
			if (userInput == 'X') {
				System.out.println("\n\tAll the best for finding the criminal!\n");
				saveData();
				break;
			} else {
				menuChoice(userInput);
			}
		}

	}

	public static void menuChoice(char userInput) {

		switch (userInput) {
		case 'A' -> {
			System.out.println("\nAdding a suspect in the Crime Network");
			System.out.println("---------------------------------------------------------");
			System.out.print("Suspect's name: ");
			input.nextLine();
			String suspectName = input.nextLine();

			int suspectAge = 0;
			boolean error = false;
			do {
				try {
					// Prompt the user for the suspect's age
					System.out.print("Suspect's age: ");
					suspectAge = input.nextInt();
					// If the age is less than 0 or more than 150
					if (suspectAge <= 0 || suspectAge >= 150) {
						throw new NegativeValueException();
					}
					// If everything went well the loop will stop iterating
					error = false;
				} catch (InputMismatchException ex) {
					// Catching an error if the input had any character
					System.out.println("\n\tError: you should input a value!\n");
					// Setting the boolean to true to iterate
					error = true;
					// Clearing the input
					input.next();
				} catch (NegativeValueException ex) {
					// Catching the thrown error from the if statement
					System.out.println("\n\tError: the age should be a positive logically correct value!\n");
					// Setting the boolean to true to repeat the loop
					error = true;
				}
			} while (error);

			// Setting the boolean to false
			error = false;
			// Initializing the suspectId
			int suspectId = 0;
			do {
				try {
					// Prompt the user for the suspect's ID
					System.out.print("Suspect's ID (xxxx): ");
					// Taking user input
					suspectId = input.nextInt();
					// If the id is an invalid ID value
					if (suspectId <= 999 || suspectId > 9999) {
						throw new InvalidIDException();
					}
					// If everything went well then the boolean will be false and the loop will not
					// iterate
					error = false;

				} catch (InputMismatchException ex) {
					System.out.println("\n\tError: you should input a 4 digit value!");
					// setting the boolean to true to repeat the loop
					error = true;
					input.next();
				} catch (InvalidIDException ex) {
					System.out.println("\n\tError: the ID should be between 1000 and 9999!\n");
					// Setting the boolean to true to repeat the loop
					error = true;
				}
			} while (error);

			// Calling a method where a unique ID would be generated for a new added suspect
			if (!checkIfIdUnique(suspectId)) {
				System.out.println("\n\tSorry, this ID already exists in the network!\n");
			} else {
				// Creating a suspect object
				Suspect suspect = new Suspect(suspectId, suspectName, suspectAge);
				// Adding the suspect in a map or a hash table with the key being the suspect's
				// ID
				allSuspects.put(suspectId, suspect);
				// Adding the suspect in the graph
				crimeNetwork.addSuspect(suspect);
				// Message to the user
				System.out.println("\n\tMessage: the suspect has been added to the network!\n");
			}
		}
		case 'B' -> {
			System.out.println("\nCreating an Association Between Two Suspects");
			System.out.println("---------------------------------------------------------");
			// Calling a method to check the validity of the entered ID's for the suspects
			int suspect1Id = suspect1Id();
			int suspect2Id = suspect2Id();
			// If one of the ID's was not found in the network
			if (findSuspectById(suspect1Id) == null || findSuspectById(suspect2Id) == null) {
				// Then we return a message
				System.out.println("\n\tInvalid: one of the suspect's ID is not in the network!\n");
			} else if (suspect1Id == suspect2Id) {
				System.out.println("\n\tInvalid: the ID must be different for each suspect!\n");
			}
			// Else if the ID's were found
			else {
				// Then the association between the two suspects will be created
				Suspect suspect1 = findSuspectById(suspect1Id);
				Suspect suspect2 = findSuspectById(suspect2Id);
				crimeNetwork.addAssociation(suspect1, suspect2);

			}
		}
		case 'C' -> {
			System.out.println("\nFinding Top Suspects");
			System.out.println("---------------------------------------------------------");
			crimeNetwork.findTopSuspects();
		}
		case 'D' -> {
			System.out.println("\nDetecting Criminal Groups");
			System.out.println("---------------------------------------------------------");
			crimeNetwork.detectCriminalGroups();
		}
		case 'E' -> {
			System.out.println("\nTrace Connections Between Two Suspects");
			System.out.println("---------------------------------------------------------");
			//Calling methods to validate the IDs of the suspects
			int suspect1Id = suspect1Id();
			int suspect2Id = suspect2Id();
			//If the IDs are the same
			if (suspect1Id == suspect2Id) {
				System.out.println("\n\tInvalid: the ID must be different for each suspect!\n");
			} else {
				crimeNetwork.traceConnections(suspect1Id, suspect2Id);
			}
		}

		case 'F' -> {
			System.out.println("\nChecking The Network Connectivity");
			System.out.println("---------------------------------------------------------");
			crimeNetwork.isNetworkConnected();
		}
		case 'G' -> {
			System.out.println("\nDisplaying Crime Network Structure");
			System.out.println("---------------------------------------------------------");
			crimeNetwork.displayNetworkStructure();
		}
		case 'H' -> {
			System.out.println("\nViewing Suspect Details");
			System.out.println("---------------------------------------------------------");
			//A method to validate the ID
			int suspectId = suspect1Id();
			crimeNetwork.viewSuspectDetails(suspectId);
		}
		case 'I' -> {
			System.out.println("\nRemoving a Suspect");
			System.out.println("---------------------------------------------------------");
			// Validating the ID
			int suspectId = suspect1Id();
			// Removing the suspect from the graph
			crimeNetwork.removeSuspect(suspectId);
			// Removing the suspect from the Hash Map
			allSuspects.remove(suspectId);
			System.out.println("\n\tMessage: suspect removed successfully\n");
		}
		case 'J' -> {
			System.out.println("\nRemoving an Association Between Two Suspects");
			System.out.println("---------------------------------------------------------");
			// A method to validate the IDs
			int suspect1Id = suspect1Id();
			int suspect2Id = suspect2Id();
			// If one of the ID's was not found in the network
			if (findSuspectById(suspect1Id) == null || findSuspectById(suspect2Id) == null) {
				// Then we return a message
				System.out.println("\n\tInvalid: one of the suspect's ID is not in the network!\n");
			} else if (suspect1Id == suspect2Id) {
				System.out.println("\n\tInvalid: the ID must be different for each suspect!\n");
			}
			// Else if the ID's were found
			else {
				// Then the association between the two suspects will be created
				Suspect suspect1 = findSuspectById(suspect1Id);
				Suspect suspect2 = findSuspectById(suspect2Id);
				crimeNetwork.removeAssociation(suspect1, suspect2);
				System.out.println("\n\tMessage: association removed between " + suspect1.getName() + " and "
						+ suspect2.getName() + "\n");
			}
		}
		case 'K' -> {
			System.out.println("\nPrinting The Crime Network As Adjacency List");
			System.out.println("---------------------------------------------------------");
			crimeNetwork.printNetwork();
		}
		default -> {
			System.out.println("\n\tInvalid: you did not select form the options!\n");
		}
		}
	}

	public static boolean checkIfIdUnique(int suspectId) {
		// The keySet() will return a list of all keys
		Set<Integer> suspectsIds = allSuspects.keySet();

		// Checks if the ID already exists
		if (suspectsIds.contains(suspectId)) {
			return false;
		}
		// If not, then the ID is unique
		else {
			return true;
		}

	}

	public static int suspect1Id() {
		boolean repeat = false;
		int suspect1Id = 0;
		do {
			try {

				System.out.print("Type the first suspect's ID: ");
				suspect1Id = input.nextInt();
				if (suspect1Id <= 999 || suspect1Id > 9999) {
					throw new InvalidIDException();
				}
				repeat = false;
			} catch (InputMismatchException ex) {
				System.out.println("\n\tError: the ID should be of 4 digits value!\n");
				repeat = true;
				input.next();
			} catch (InvalidIDException ex) {
				System.out.println("\n\tError: the ID should be a positive 4 digits value!\n");
				repeat = true;
			}

		} while (repeat);

		return suspect1Id;

	}

	public static int suspect2Id() {

		boolean repeat = false;
		int suspect2Id = 0;
		do {
			try {

				System.out.print("Type the second suspect's ID: ");
				suspect2Id = input.nextInt();
				if (suspect2Id <= 999 || suspect2Id > 9999) {
					throw new InvalidIDException();
				}

				repeat = false;
			} catch (InputMismatchException ex) {
				System.out.println("\n\tError: the ID should be of 4 digits value!\n");
				repeat = true;
				input.next();
			} catch (InvalidIDException ex) {
				System.out.println("\n\tError: the ID should be a positive 4 digits value!\n");
				repeat = true;
			}

		} while (repeat);

		return suspect2Id;
	}

	public static Suspect findSuspectById(int suspectId) {
		return allSuspects.get(suspectId);
	}

	public static void saveData() {
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
			oos.writeObject(crimeNetwork);
			oos.writeObject(allSuspects);
			System.out.println("\n\tData saved successfully to " + FILE_NAME);
		} catch (IOException e) {
			System.err.println("\n\tError saving data: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@SuppressWarnings("unchecked")
	public static void loadData() {
		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
			crimeNetwork = (CrimeNetwork) ois.readObject();
			allSuspects = (Map<Integer, Suspect>) ois.readObject();
			System.out.println("\n\tData loaded successfully from " + FILE_NAME);
		} catch (FileNotFoundException e) {
			System.out.println("\n\tNo saved data found. Starting with a new crime network.");
		} catch (IOException | ClassNotFoundException e) {
			System.err.println("\n\tError loading data: " + e.getMessage());
			e.printStackTrace();
		}
	}
}