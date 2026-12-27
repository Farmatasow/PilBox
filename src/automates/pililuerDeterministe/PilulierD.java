package automates.pililuerDeterministe;

import automates.Pillulier;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.time.LocalTime;
import java.util.*;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * this classe is an DFA (deterministe final automaton) that alllow to check the
 * sequences of character
 * PilulierD
 */
public class PilulierD extends Pillulier {
  public PilulierD(String fileName) throws FileNotFoundException {
    super(fileName);

  }

  /**
   * checked if the the DFA don't have an invalide transition
   * 
   * @param maList a list of states
   * @return true all state have an not empty transition and the trensitions
   *         should be different to epsilon
   */
  private boolean allStateAnNotEmptyTransitionsDFA() {
    // List <String> stateString = (List<String>) states ;
    // for (String elt : stateString){
    // if( !(dicTransitions.keySet().contains(elt))){
    // return false ;
    // }
    // }
    return true;
  }

  /**
   * this functionchecked if all the aphabets on each transitions of an DFA
   * 
   * @param alphabet the alpabet of the automate
   * @return true when all transition are correct
   */
  public boolean allLetterhasAnValidtransitions() {
    Iterator<String> datakeys = dictObject.keys();

    boolean find = true;
    while (datakeys.hasNext()) {
      String key = datakeys.next();
      // recuperation d'une cle (d'une transitions)
      JSONObject transition = dictObject.optJSONObject(key);
      for (int i = 0; i <= alphabet.length(); i++) {
        if (transition.getString(alphabet.getString(i)) == null) {
          find = false;
        }
      }
    }
    return find == true;

  }

  /**
   * checked if the dfa is valid(the correct format)
   * 
   * @return true when the format is correct
   */
  @Override
  public boolean isCorrectAFD() {

    return allLetterhasAnValidtransitions() && (allStateAnNotEmptyTransitionsDFA());
  }

  public boolean isCorrectNFA() {
    return true;
  }

  // calculer l'etat atteint apres la lecture d'un mot
  public String reachedState(String word) {
    String c = "";
    String key = dictObject.keys().next();
    String state;// a initialise apr l'etat innitial dans alphabet state
    Character stringatteint = ' ';
    for (int i = 0; i < word.length(); i++) {
      JSONObject transition = this.getATransition(key);
      c = word.charAt(i) + "";
      state = transition.getString(c);

      c = state;
    }
    return c;

  }

  /**
   * this method allow to check if the word is accepted or not by an
   * DFA(deterministz final automate)
   * 
   * @param word a sequence of caracters to test
   * @return boolean true when the word is accepted by the DFA
   */

  public boolean isAccepted(String word) {

    String state = "s0"; // État initial

    int i = 0;

    while (i < word.length()) {

      JSONObject contenu = this.getATransition(state);

      String symbol = word.substring(i, i + 1);

      // Vérifier si une transition existe pour ce symbole
      if (!contenu.has(symbol)) {
        return false;
      }

      // Récupérer l'état suivant
      state = contenu.getString(symbol);

      System.out.println("État : " + state
          + " | Symbole : " + symbol);

      i++;
    }

    // Vérifier si l'état final atteint est un état final de l'automate
    return isIn(finalStates, state);
  }

  /**
   * checked if an string is in the jsonarray
   * 
   * @param finalStates array of state
   * @param c
   * @return true when c is in the finalStates
   */
  private boolean isIn(JSONArray finalStates, String c) {

    for (int i = 0; i < finalStates.length(); i++) {
      if (c.equals(finalStates.getString(i))) {
        return true;
      }

    }
    return false;
  }

}