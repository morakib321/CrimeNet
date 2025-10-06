<h1>CrimeNet – Criminal Network Investigation System</h1>

<p><strong>CrimeNet</strong> is a Java-based system designed to simulate and analyze criminal networks. 
It allows investigators to add suspects, create associations between them, detect criminal groups, 
and trace connections within the network. The system uses a combination of <strong>HashMaps</strong> 
and graph structures to efficiently manage and retrieve network data. This project was developed for 
<strong>CSC301: Data Structures and Algorithms (Fall 2024)</strong>.</p>

<hr>

<h2>Objective</h2>
<p>
The main goal of this project is to provide a tool for managing criminal networks, enabling investigators 
to track suspects, analyze relationships, identify key players, and assess the overall connectivity of 
the network. The system ensures structured data management and persistent storage across sessions.
</p>

<hr>

<h2>Learning Outcomes</h2>
<ul>
  <li>Apply Object-Oriented Programming principles such as encapsulation, inheritance, and abstraction in Java.</li>
  <li>Use data structures like HashMaps and graphs to model and manipulate complex relationships.</li>
  <li>Implement file serialization for persistent storage of network and suspect data.</li>
  <li>Develop problem-solving and analytical skills by simulating criminal network operations.</li>
</ul>

<hr>

<h2>Project Structure</h2>

<pre>
CrimeNet/
│
├── CrimeNetwork.java
├── CrimeNetTest.java
├── Suspect.java
├── InvalidIDException.java
├── NegativeValueException.java
└── README.html
</pre>

<p>Each file contributes to a specific part of the system — from handling suspects and associations 
to managing the network structure and data persistence.</p>

<hr>

<h2>Setup Instructions</h2>

<ol>
  <li>Clone this repository:
    <pre><code>git clone https://github.com/morakib321/CrimeNet.git</code></pre>
  </li>
  <li>Open the project in your preferred Java IDE (IntelliJ IDEA, Eclipse, or VS Code).</li>
  <li>Ensure the project directory is writable to save the serialized file <code>CrimeNetworkFile.ser</code>.</li>
  <li>Run the <code>CrimeNetTest.java</code> file to start the interactive system.</li>
</ol>

<hr>

<h2>System Features</h2>

<h3>1. Suspect Management</h3>
<ul>
  <li>Add new suspects with unique IDs, names, and ages.</li>
  <li>Remove suspects from the network as needed.</li>
  <li>View detailed information about any suspect.</li>
</ul>

<h3>2. Network Associations</h3>
<ul>
  <li>Create and remove relationships between suspects.</li>
  <li>Detect groups of connected suspects (criminal groups).</li>
  <li>Trace connections between any two suspects in the network.</li>
</ul>

<h3>3. Network Analysis</h3>
<ul>
  <li>Identify top suspects based on their network connections.</li>
  <li>Check whether the criminal network is fully connected.</li>
  <li>Display the network structure in a readable format.</li>
  <li>Print the network as an adjacency list for analysis.</li>
</ul>

<h3>4. Persistent Data Storage</h3>
<ul>
  <li>Save the current state of the network and suspects to a serialized file.</li>
  <li>Load previously saved data automatically on system startup.</li>
</ul>

<hr>

<h2>Key Classes Explained</h2>
<ul>
  <li><strong>CrimeNetTest.java</strong> – Main class handling user interaction and menu operations.</li>
  <li><strong>CrimeNetwork.java</strong> – Core class representing the criminal network and graph operations.</li>
  <li><strong>Suspect.java</strong> – Represents a suspect with ID, name, and age.</li>
  <li><strong>InvalidIDException.java</strong> &amp; <strong>NegativeValueException.java</strong> – Custom exceptions for input validation.</li>
</ul>

<hr>

<h2>Future Improvements</h2>
<ul>
  <li>Add a graphical user interface for visualizing the network and suspect relationships.</li>
  <li>Implement weighted connections based on the strength of associations.</li>
  <li>Include advanced analytics to identify key players and predict criminal activity.</li>
  <li>Integrate a database for scalable and long-term data storage.</li>
</ul>

<hr>
