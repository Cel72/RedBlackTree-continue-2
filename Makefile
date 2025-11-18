<<<<<<< HEAD
all: BackendInterface.java Backend.java CarEntry.java  Car.java  Placeholder.java IterableMultiKeySortedCollectionInterface.java KeyListInterface.java SortedCollectionInterface.java FrontendInterface.java BackendDeveloperTests.java 
	javac BackendInterface.java
	javac Backend.java
	javac CarEntry.java
	javac Car.java
	javac Placeholder.java
	javac IterableMultiKeySortedCollectionInterface.java
	javac KeyListInterface.java
	javac SortedCollectionInterface.java
	javac FrontendInterface.java
	javac -cp .:../junit5.jar BackendDeveloperTests.java
runBDTests: all
	java -jar ../junit5.jar --class-path=. --select-class=BackendDeveloperTests
clean:
	rm *.class
=======
runFDTests: BackendInterface.java CarEntry.java BackendPlaceholder.java Frontend.java FrontendDeveloperTests.java TextUITester.java
	javac BackendInterface.java
	javac CarEntry.java
	javac BackendPlaceholder.java
	javac Frontend.java 
	javac TextUITester.java
        javac -cp .:../junit5.jar FrontendDeveloperTests.java
clean: BackendInterface.class CarEntry.class BackendPlaceholder.class Frontend.class TextUITester.class
	rm BackendInterface.class
	rm CarEntry.class
	rm BackendPlaceholder.class
	rm Frontend.class
	rm TextUITester.class
>>>>>>> origin/frontend
