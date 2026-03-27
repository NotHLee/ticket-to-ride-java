# Instructions on Creating and Running Executable

## Requirements

- JRE must be Java 26 or later — [Download here](https://www.oracle.com/java/technologies/downloads/)

---

## Creating the Executable in IntelliJ Idea

1. Navigate to **File** → **Project Structure** → **Artifacts**
2. Click on the **+** icon
3. Select **JAR** → **From modules with dependencies**
4. Module = folder which contains the source file and main class
5. Main class = class which contains the main() method
6. Click **OK**
7. Navigate to **Build** → **Build Artifacts** → select Artifact → **Build**
8. The executable `.jar` file will be created in `out/artifacts/<artifact_name>/<artifact_name>.jar` 

---

## Running the Executable in Terminal

1. Navigate to the directory with the executable `.jar` file 
2. Run `java -jar <artifact_name>.jar`