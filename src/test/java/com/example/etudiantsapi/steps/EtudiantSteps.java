package com.example.etudiantsapi.steps;

import com.example.etudiantsapi.model.Etudiant;
import io.cucumber.java.en.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;

public class EtudiantSteps {

    private Etudiant etudiant;
    private int age;

    @Given("un étudiant avec la date de naissance {string}")
    public void unEtudiantAvecLaDateDeNaissance(String date) {
        etudiant = new Etudiant();
        etudiant.setDateNaissance(LocalDate.parse(date));
    }

    @When("on calcule son âge")
    public void onCalculeSonAge() {
        age = etudiant.age();
    }

    @Then("l'âge retourné doit être {int}")
    public void lAgeRetourneDoit(int ageAttendu) {
        assertEquals(ageAttendu, age);
    }
}
