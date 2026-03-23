#include <iostream>
#include <string>

class Pet {
protected:
    std::string name;
    std::string species;
    int hunger;
    int happiness;

public:
    Pet(std::string petName, std::string petSpecies) : name(petName), species(petSpecies), hunger(0), happiness(100) {}

    virtual void feed() {
        hunger -= 10;
        happiness += 5;
        std::cout << name << " is fed and happier now!" << std::endl;
    }

    virtual void play() {
        hunger += 5;
        happiness += 10;
        std::cout << name << " is playing and having fun!" << std::endl;
    }

    virtual void displayStatus() {
        std::cout << name << " (Species: " << species << ") - Hunger: " << hunger << ", Happiness: " << happiness << std::endl;
    }

    virtual ~Pet() {
        std::cout << name << " has peacefully passed away. Rest in peace, dear " << name << "." << std::endl;
    }
};

class Dog : public Pet {
public:
    Dog(std::string petName) : Pet(petName, "Dog") {}

    void feed() override {
        hunger -= 15;
        happiness += 7;
        std::cout << name << " eagerly devours the food! Woof! Woof!" << std::endl;
    }

    void play() override {
        hunger += 8;
        happiness += 15;
        std::cout << name << " fetches the ball and wags its tail happily!" << std::endl;
    }

    void displayStatus() override {
        std::cout << name << " the Dog - Hunger: " << hunger << ", Happiness: " << happiness << std::endl;
    }
};

int main() {
    std::string petName;
    std::cout << "Enter your pet's name: ";
    std::cin >> petName;

    Pet* myPet = new Dog(petName); // Creating a Dog object through polymorphism

    myPet->feed(); // Polymorphic behavior
    myPet->play();
    myPet->displayStatus();

    delete myPet; // Cleanup and call destructor

    return 0;
}
