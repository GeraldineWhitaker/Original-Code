import java.util.ArrayList;
import java.util.Scanner;

public class Driver {
    private static ArrayList<Dog> dogList = new ArrayList<Dog>();
    private static ArrayList<Monkey> monkeyList = new ArrayList<Monkey>();
    private static String option = "";
    private static Scanner scanner = new Scanner(System.in);
    private static String[] monkeySpecies = {"Capuchin", "Guenon", "Marmoset", "Squirrel Monkey", "Tamarin"};
    
    public static void main(String[] args) {

   
        initializeDogList();
        initializeMonkeyList();

        // loop that prompts the user for input
        while (!option.equals("q")) {
        	displayMenu();
        	option = scanner.nextLine();
        	
        	switch(option) {
        	case "1":
        		intakeNewDog(scanner);
        		break;
        	case "2":
        		intakeNewMonkey(scanner);
        		break;
        	case "3":
        		reserveAnimal(scanner);
        		break;
        	case "4":
        		printAnimals("dog");
        		break;
        	case "5":
        		printAnimals("monkey");
        		break;
        	case "6":
        		printAnimals("available");
        		break;
        	}
        }
        
        System.out.println("Thanks for using Grazioso Salvare");
    }

    // Method that prints the menu options
    public static void displayMenu() {
        System.out.println("\n\n");
        System.out.println("\t\t\t\tRescue Animal System Menu");
        System.out.println("[1] Intake a new dog");
        System.out.println("[2] Intake a new monkey");
        System.out.println("[3] Reserve an animal");
        System.out.println("[4] Print a list of all dogs");
        System.out.println("[5] Print a list of all monkeys");
        System.out.println("[6] Print a list of all animals that are not reserved");
        System.out.println("[q] Quit application");
        System.out.println();
        System.out.println("Enter a menu selection");
    }


    // Adds dogs to a list for testing
    public static void initializeDogList() {
        Dog dog1 = new Dog("Spot", "German Shepherd", "male", "1", "25.6", "05-12-2019", "United States", "intake", false, "United States");
        Dog dog2 = new Dog("Rex", "Great Dane", "male", "3", "35.2", "02-03-2020", "United States", "Phase I", false, "United States");
        Dog dog3 = new Dog("Bella", "Chihuahua", "female", "4", "25.6", "12-12-2019", "Canada", "in service", true, "Canada");

        dogList.add(dog1);
        dogList.add(dog2);
        dogList.add(dog3);
    }


    // Adds monkeys to a list for testing
    //Optional for testing
    public static void initializeMonkeyList() {
    	Monkey monkey1 = new Monkey("George", "Macaque", "male", "1", "25.6", "05-12-2022", "Uniited States", "intake", false, "United States", "12.5", "20.4", "27.6"); 
    	Monkey monkey2 = new Monkey("Lola", "Tamarin", "female", "3", "25.6", "08-15-2020", "United States", "intake", false, "United States", "12.5", "20.4", "27.6");
    	Monkey monkey3 = new Monkey("Yoda", "Squirrel Monkey", "male", "4", "25.6", "02-06-2019", "Canada", "intake", false, "Canada", "12.5", "20,4", "27.6");
   
    	monkeyList.add(monkey1);
    	monkeyList.add(monkey2);
    	monkeyList.add(monkey3);
    }

    // Validate input to check that dog is not already in list
    public static void intakeNewDog(Scanner scanner) {
    	System.out.println("What is the dog's name?");
        String name = scanner.nextLine();
    	for(Dog dog: dogList) {
    		if(dog.getName().equalsIgnoreCase(name)) {
    			System.out.println("\n\nThis dog is already in our system\n\n");
    			return; //returns to menu
    		}
        }
  //Instantiate and add the new dog to the appropriate list 
    
        System.out.println("What is the dog's breed?");
        String breed = scanner.nextLine();
        System.out.println("What is the dog's gender?");
        String gender = scanner.nextLine();
        System.out.println("What is the dog's age?");
        String age = scanner.nextLine();
        System.out.println("What is the dog's weight?");
        String weight = scanner.nextLine();
        System.out.println("What is the dog's acquisition date?");
        String acquisitionDate = scanner.nextLine();
        System.out.println("What is the dog's acquisition country?");
        String acquisitionCountry = scanner.nextLine();
        System.out.println("What is the dog's trainingStatus?");
        String trainingStatus = scanner.nextLine();
        System.out.println("What is the dog's in service country?");
        String inServiceCountry = scanner.nextLine();
        
        Dog dog = new Dog(name, breed, gender, age, weight, acquisitionDate, acquisitionCountry, trainingStatus, false, inServiceCountry);

        dogList.add(dog);
    }

    // Validate input to check that monkey is not already in list
    public static void intakeNewMonkey(Scanner scanner) {
        System.out.println("What is the monkey's name?");
        String name = scanner.nextLine();
        for(Monkey monkey: monkeyList) {
        	if(monkey.getName().equalsIgnoreCase(name)) {
        		System.out.println("\n\nThis monkey is already in our system\n\n");
        		return; //returns to menu
        	}
        }
        // Check that input is an acceptable species
        System.out.println("What is the monkey's species?");
        String species = scanner.nextLine();
        boolean acceptedSpecies = false;
        for(String monkeySpecies: monkeySpecies) {
        	if(monkeySpecies.equalsIgnoreCase(species)) {
        		acceptedSpecies = true;
        	}
        }
        
        if(!acceptedSpecies) {
        	System.out.println("\n\nWe do not accept this species\n\n");
        	return; // return to menu
        }

      //Instantiate and add the new monkey to the appropriate list 
            System.out.println("What is the monkey's gender?");
            String gender = scanner.nextLine();
            System.out.println("What is the monkey's age?");
            String age = scanner.nextLine();
            System.out.println("What is the monkey's weight?");
            String weight = scanner.nextLine();
            System.out.println("What is the monkey's acquisition date?");
            String acquisitionDate = scanner.nextLine();
            System.out.println("What is the monkey's acquisition country?");
            String acquisitionCountry = scanner.nextLine();
            System.out.println("What is the monkey's training status?");
            String trainingStatus = scanner.nextLine();
            System.out.println("What is the monkey's in service country?");
            String inServiceCountry = scanner.nextLine();
            System.out.println("What is the monkey's tail length?");
            String tailLength = scanner.nextLine();
            System.out.println("What is the monkey's height?");
            String height = scanner.nextLine();
            System.out.println("What is the monkey's body length?");
            String bodyLength = scanner.nextLine();
            Monkey monkey = new Monkey(name, species, gender, age, weight, acquisitionDate, acquisitionCountry, trainingStatus, false, inServiceCountry, tailLength, height, bodyLength);
            
           monkeyList.add(monkey);
           
           for(Monkey primate: monkeyList) {
        	   System.out.println(primate.getName());
           }
        }

        // Reserves an available animal based on user input, or tells user there are no available animals to reserve
        public static void reserveAnimal(Scanner scanner) {
            System.out.println("Which type of animal is being reserved? (Dog or Monkey)");
            String animalType = scanner.nextLine();
            System.out.println("For which country will you need the animal?");
            String country = scanner.nextLine();
            boolean animalReserved = false;
            if(animalType.equals("Dog") || animalType.equals("dog")) {
            	for(Dog dog: dogList) {
            		if(dog.getAcquisitionLocation().equals(country)) {
            			dog.setReserved(true);
            			animalReserved = true;
            		}
            	}
            }
            else if(animalType.equals("Monkey") || animalType.equals("monkey")) {
            	for(Monkey monkey: monkeyList) {
            		if(monkey.getAcquisitionLocation().equals(country)) {
            			monkey.setReserved(true);
            			animalReserved  = true;
            		}
            	}
            }
            else {
            	System.out.println("We do not provide that type of animal");
            	return;
            }
            if(animalReserved) {
            	System.out.println("A " + animalType + " has been reserved");
            }
            else {
            	System.out.println("There are no " + animalType + "'s available in " + country + " at this time");
            }
        }


        // output information about animal based on user input 
        public static void printAnimals(String printAnimalType) {
        	String header = "Name | Type | Training Status | In Service Country";
            System.out.println(header);
            if(printAnimalType.equals("dog")) {
            	for(Dog dog: dogList) {
            		System.out.println(dog.getName() + " | " + dog.getBreed() + " | " + dog.getTrainingStatus() + " | " + dog.getInServiceLocation());
            	}
            }
            if(printAnimalType.equals("monkey")) {
            	for(Monkey monkey: monkeyList) {
            		System.out.println(monkey.getName() + " | " + monkey.getSpecies() + " | " + monkey.getTrainingStatus() + " | " + monkey.getInServiceLocation());
            	}
            }
            if(printAnimalType.equals("available")) {
            	for(Dog dog: dogList) {
            		if(!dog.getReserved()) {
            			System.out.println(dog.getName() + " | " + dog.getBreed() + " | " + dog.getTrainingStatus() + " | " + dog.getInServiceLocation());
            		}
            	}
            }
            	for(Monkey monkey: monkeyList) {
            		if(!monkey.getReserved()) {
            			System.out.println(monkey.getName() + " | " + monkey.getSpecies() + " | " + monkey.getTrainingStatus() + " | " + monkey.getInServiceLocation());
            		
            			
            		}
            	}
        }
}

