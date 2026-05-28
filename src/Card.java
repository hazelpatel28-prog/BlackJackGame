public class Card {
    private String name;
    private String suite;
    private int value;

    public Card(String nameInput, String suiteInput) {
        name = nameInput;
        suite = suiteInput;
        if(name == "Ace"){
            value = 11;
        }
        else if(name == "Jack"){
            value = 10;
        }
        else if(name == "King"){
            value = 10;
        }
        else if(name == "Queen"){
            value = 10;
        }
        else{
            value = Integer.parseInt(name);
        }
    }

    // GETTERS
    public String getName() {
        return name;
    }

    public String getSuite() {
        return suite;
    }

    public int getValue() {
        return value;
    }

    // SETTERS
    public void setName(String newName) {
        name = newName;
    }

    public void setSuite(String newSuite) {
        suite = newSuite;
    }

    public void setValue(int newValue) {
        value = newValue;
    }

    public void printInfo() {
        System.out.println(name + " of " + suite);
    }

}
