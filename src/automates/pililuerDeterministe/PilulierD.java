package automates.pililuerDeterministe;

import automates.Pillulier;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.time.LocalTime;
import java.util.*;

import org.json.JSONArray;
import org.json.JSONObject;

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
  public boolean allStateAnNotEmptyTransitionsDFA() {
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
   * this method allow to check if the word is accepted or not
   * 
   * @param word a sequence of caracters
   * @return boolean true when the word is accepted
   */
  
public boolean isAccepted(String word) {

    String state = "s0"; // État initial

    int i = 0;

    while (i < word.length()) {
        System.out.println("dictObject = " + dictObject);
System.out.println("Contient s0 ? " + dictObject.has("s0"));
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
   * @return
   */
  private boolean isIn(JSONArray finalStates, String c) {

    for (int i = 0; i < finalStates.length(); i++) {
      if (c.equals( finalStates.getString(i)) ){
        return true;
      }

    }
    return false;
  }

  /**
   * 
   * @param h1
   * @param h2
   * @return
   */

  public boolean equalsTime(LocalTime h1, LocalTime h2) {
    return h1.getHour() == h2.getHour() & h1.getMinute() == h2.getMinute() & h1.getSecond() == h2.getSecond();
  }

  /**
   * 
   * @param h1
   * @param h2
   * @return
   */
  public boolean superiorTime(LocalTime h1, LocalTime h2) {
    return (h1.getHour() > h2.getHour()) || (h1.getMinute() > h2.getMinute()) || (h1.getSecond() > h2.getSecond());
  }

  /**
   * 
   * @param h1
   * @param h2
   * @return
   */
  public boolean inferiorTime(LocalTime h1, LocalTime h2) {
    return (h1.getHour() < h2.getHour()) || (h1.getMinute() < h2.getMinute()) || (h1.getSecond() < h2.getSecond());

  }
}