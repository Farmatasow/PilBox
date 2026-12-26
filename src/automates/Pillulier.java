package automates;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;

import pillBox.Box;
import pillBox.Medication;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.*;
import java.io.FileNotFoundException;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.*;
import java.util.*;

import utils.*;

public abstract class Pillulier {
    public Map<String, Object> dicTransitions;
    protected String fileName;
    protected JSONArray states;
    protected JSONArray alphabet;
    protected JSONObject dictObject;
    protected JSONArray finalStates;
    protected JSONArray initialStates;
    private JSONObject P;
    private Box[] pillBoxs;
    private Boolean OPEN = false;

    /*
     * dans cette classe on chargevl'automate avec le fichier json ,afficher un
     * automate verifier l'automate est bien definie se
     *
     */
    public Pillulier(String filename) throws FileNotFoundException {
        this.dicTransitions = new HashMap<>();
        this.states = states;
        this.alphabet = alphabet;
        this.fileName = fileName;
        this.initialStates = initialStates;
        this.pillBoxs = new Box[7];
        // initialisations du pilulier
        for (int i = 0; i <= 6; i++) {
            pillBoxs[i] = new Box();
        }

        // ajout des jours de la semaine
        pillBoxs[0].addDay(DayOfWeek.MONDAY);
        pillBoxs[1].addDay(DayOfWeek.TUESDAY);
        pillBoxs[2].addDay(DayOfWeek.WEDNESDAY);
        pillBoxs[3].addDay(DayOfWeek.THURSDAY);
        pillBoxs[5].addDay(DayOfWeek.SATURDAY);
        pillBoxs[4].addDay(DayOfWeek.FRIDAY);

        pillBoxs[6].addDay(DayOfWeek.SUNDAY);

        FileReader reader = new FileReader("/home/farmata-sall/ProjetPerso/Perso/src//utils/PillBoxDeterministe.json");
        this.P = new JSONObject(new JSONTokener(reader));

        this.dictObject = P.getJSONObject("transitions");

        this.charAutomate();
        this.finalStates = P.getJSONArray("finalStates");

    }

    /**
     * allow to charge all transitions of an json file in dicTransitions
     */
    public void charAutomate() {

        try {
            FileReader reader = new FileReader("/home/farmata-sall/ProjetPerso/Perso/src/PillBoxDeterministe.json");
            JSONObject P = new JSONObject(new JSONTokener(reader));
            Iterator<String> entries = P.keys();

            dicTransitions = P.getJSONObject("transitions").toMap();
            JSONObject dictObject = P.getJSONObject("transitions");
            System.out.println(dictObject.toString());
            // affichache des cles

            Iterator<String> keys = dictObject.keys();

            states = P.getJSONArray("states");
            alphabet = P.getJSONArray("alphabet");
            finalStates = P.getJSONArray("finalStates");

            System.out.println("Affichage des donnée de l'automate");
            // contenue de chaque cles
            JSONObject transitions = P.getJSONObject("transitions");

            while (entries.hasNext()) {
                String entryKey = entries.next();
                System.out.println(entryKey);
                // JSONObject entry = P.getJSONObject(entryKey);

                // System.out.println("\t" + entry);

            }
        } catch (Exception FileNotFoundException) {
            System.out.println("file not found");
        }
    }

    /*
     * cheched if charged NFa is in correct form of an nfa
     */
    public abstract boolean isCorrectAFD();

    /* checked if the charge DFA has correcte formation on an DFA */
    public abstract boolean isCorrectNFA();

    /**
     * allow to get dict OBject
     * 
     * @return the dict object
     */
    public JSONObject getdictOblect() {
        return this.dictObject;
    }

    /**
     * 
     * @return
     */
    public JSONArray getStatesObject() {
        return this.states;
    }

    /**
     * allow to get the Keys of all transitions
     * 
     * @return
     */
    public Iterator<String> getTransitionKeys() {
        return dictObject.keys();
    }

    /**
     * 
     * @param key
     * @return
     */
    public JSONObject getATransition(String key) {
        JSONObject contenu = dictObject.getJSONObject(key);
        return contenu;
    }

    /**
     * alllow to get the finale states
     * 
     * @return the finales states
     */
    public JSONArray getFinalStateArray() {
        return this.finalStates;
    }

    /**
     * to get the initial state
     * 
     * @return
     */
    public JSONArray getInitialStates() {
        return this.initialStates;
    }

    public String ScannValue() {

        String str = "";

        Scanner sc = new Scanner(System.in);
        str = sc.nextLine();

        return str;

    }

    /**
     * this method is to add an medications on the pillBox to the corresponding day
     * 
     * @param day       the corresponding day
     * @param m         the medication to add
     * @param tDateTime the Locale date time
     */
    public void addMedications(DayOfWeek day, Medication m, LocalDateTime tDateTime) {

        for (int i = 0; i <= 6; i++) {

            if (pillBoxs[i].getDayOfWeeks().equals(day)) {
                pillBoxs[i].addMedication(m);

            }
        }
    }

    /**
     * allow to open the Box
     * 
     * @param day the day to open
     */
    public void OpenBox(DayOfWeek day) {
        for (int i = 0; i <= 6; i++) {
            // System.out.println(pillBoxs[i].getDayOfWeeks());
            if (pillBoxs[i].getDayOfWeeks().equals(day)) {
                OPEN = true;
            }
        }
    }

    /**
     * this method allow to close the box
     * 
     * @param day the corresponding day to close on the pillBox
     */
    public void CloseBox(DayOfWeek day) {
        for (int i = 0; i <= 6; i++) {
            if (pillBoxs[i].getDayOfWeeks().equals(day) && OPEN == true) {
                OPEN = false;
            }
        }
    }
}
