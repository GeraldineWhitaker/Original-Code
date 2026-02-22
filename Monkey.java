
public class Monkey extends RescueAnimal{
	public String species;
	public String tailLength;
	public String height;
	public String bodyLength;
	
	// Constructor
	public Monkey(String name, String species, String gender, String age, 
	String weight, String acquisitionDate, String acquisitionCountry, 
	String trainingStatus, boolean reserved, String inServiceCountry,
	String tailLength, String height, String bodyLength) {
		setName(name);
		setSpecies(species);
		setGender(gender);
		setAge(age);
		setWeight(weight);
		setAcquisitionDate(acquisitionDate);
		setTrainingStatus(trainingStatus);
		setReserved(reserved);
		setInServiceCountry(inServiceCountry);
		this.height = height;
		this.tailLength = tailLength;
		this.bodyLength = bodyLength;
	}
	// Mutator that assigns input to species 
	public void setSpecies(String species) {
		this.species = species;
	}
	// Mutator that assigns input to tailLength
	public void setTailLength(String tailLength) {
		this.tailLength = tailLength;
	}
	// Mutator that assigns input to height
	public void setHeight(String height) {
		this.height = height;
	}
	// Mutator that assigns input to bodyLength
	public void setBodyLength(String bodyLength) {
		this.bodyLength = bodyLength;
	}
	// Accessor that is used to output species
	public String getSpecies() {
		return species;
	}
	// Accessor that is used to output tailLength
	public String getTailLength() {
		return tailLength;
	}
	// Accessor that is used to output height
	public String getHeight() {
		return height;
	}
	// Accessor that is used to output bodyLength
	public String getBodyLength() {
		return bodyLength;
	}

}
