
import java.io.*;
import java.text.Format;
import java.time.*;
import java.util.*;

import utils.*;
import automates.pililuerDeterministe.PilulierD;
import pillBox.*;

public class PilulierMain {

  /**
   * this method allow to write on the PillBoxhistory.txt the historic of the
   * medication in the Map
   * 
   * @param PillBoxHistory
   */
  private static void writePillBoxHistory(Map<DayOfWeek, String> PillBoxHistory) {
    if (!PillBoxHistory.isEmpty()) {
      try {
        FileWriter writer = new FileWriter("PillBoxHistory.txt", true);
        for (Map.Entry<DayOfWeek, String> entry : PillBoxHistory.entrySet()) {
          writer.write(entry.getKey() + ": " + entry.getValue() + "\n");
        }
        writer.close();
      } catch (IOException e) {
        System.out.println("An error occurred while writing to the file.");
        e.printStackTrace();
      }
    } else {
      try {
        FileWriter writer = new FileWriter("PillBoxHistory.txt", true);

      } catch (IOException e) {
        System.out.println("An error occurred while writing to the file.");
        e.printStackTrace();
      }

    }

  }

  /**
   * this method allow to read the PillBoxhistory.txt and fill the map with the
   * historic of the medication
   * 
   * @param file
   * @param dosingdayMap
   * @param PillBoxHistory
   */
  private static void readPillboxHistory(String file, Map<LocalDateTime, String> dosingdayMap,
      Map<DayOfWeek, String> PillBoxHistory) {
    try (BufferedReader bReader = new BufferedReader(
        new InputStreamReader(new FileInputStream(file), "UTF-8"))) {

      String line;

      while ((line = bReader.readLine()) != null) {

        String[] tab = line.split(":");

        DayOfWeek day = DayOfWeek.valueOf(tab[0].trim());
        String medicament = tab[1];
        PillBoxHistory.put(day, medicament);

        String value = "";
        String valString = "";

        LocalDateTime date = null;
        for (LocalDateTime elt : dosingdayMap.keySet()) {
          if (elt.getDayOfWeek() == day) {
            value = "x";
            date = elt;
            valString = dosingdayMap.get(elt);

          }

        }
        dosingdayMap.put(date, medicament);

      }
    }

    catch (IOException e) {

      e.printStackTrace();
    }
    // recuperation des donnees deja configure
    String line = null;

    /**
     * this method allow to read the PillBoxhistory.txt and fill the map with the
     * historic of the medication
     * 
     * @param file
     * @param dosingdayMap
     * @param PillBoxHistory
     */
  }

  public static boolean medicationIstaken(DayOfWeek day, Map<DayOfWeek, String> PillBoxHistory) {
    if (PillBoxHistory.containsKey(day)) {
      return true;
    }
    return false;
  }

  /**
   * Allow to cleean the PillboxHistory.xt when we are sunday
   * 
   * @param day
   * @param PillBoxHistory
   */
  public static void cleanPillBoxHistory(Map<DayOfWeek, String> PillBoxHistory) {
    if (PillBoxHistory.containsKey(DayOfWeek.SUNDAY)) {
      for (DayOfWeek day : PillBoxHistory.keySet()) {
        PillBoxHistory.remove(day);
      }
    }
    // suppression du contenue du file
  }

  public static void main(String[] args) throws InterruptedException, IOException {

    LocalDateTime maintenant = LocalDateTime.now();
    maintenant.getHour();
    PilulierD PillBox;
    PillBox = new PilulierD("/home/farmata-sall/ProjetPerso/Perso/src//utils/PillBoxDeterministe.json");

    Map<DayOfWeek, String> PillBoxHistory;
    PillBoxHistory = new HashMap<>();
    // ajout des horaires de prise de chaque jours
    PillBoxConfiguration configure = new PillBoxConfiguration();
    Map<DayOfWeek, LocalDateTime> dosingTimeMap = new LinkedHashMap<>();
    Map<LocalDateTime, String> dosingdayMap = new LinkedHashMap<>();
    dosingTimeMap = configure.getDayMap();
    dosingdayMap = configure.getdosMap();

    // remplire le pulluier

    System.out.println("Jours et horaire de prises:");
    // Affichage des horraires de prises et ajout de mediament au pilulier
    for (DayOfWeek elt : dosingTimeMap.keySet()) {
      System.out.println(elt + " : " + dosingTimeMap.get(elt));
    }
    System.out.println("medicament et date de prise");
    for (LocalDateTime elt : dosingdayMap.keySet()) {
      System.out.println(elt + " : " + dosingdayMap.get(elt));
      // PillBox.addMedications(dosingdayMap.get(elt).getDayOfWeek(), new
      // Medication(elt), maintenant);
    }

    String ansewer = "";
    String str = "";
    boolean hasNext = true;
    Iterator<DayOfWeek> it = dosingTimeMap.keySet().iterator();
    DayOfWeek day = it.next();
    while (hasNext) {
      readPillboxHistory("PillBoxHistory.txt", dosingdayMap, PillBoxHistory);
      // jour ur j et medicament non encore pris pour ce jour
      // TODO essayer de changer la condition pour que daans configure.txt il est y
      // est plusieur jours enregistrer
      if (dosingTimeMap.get(day).getDayOfMonth() == maintenant.getDayOfMonth()
          && !(medicationIstaken(day, PillBoxHistory))) {
        System.out.println("Hi! today it's " + day);
        LocalDateTime dosTime = dosingTimeMap.get(day);

        // recuperer le champs heures
        System.out.println("your medication time is :" + dosTime.getHour() + ":" + dosTime.getMinute());

        maintenant = LocalDateTime.now();
        System.out.println("  now it's:" + maintenant.getHour() + ":" + maintenant.getMinute());

        if ((maintenant.getHour() >= dosTime.getHour())) {
          PillBox.OpenBox(day);
          if (maintenant.getHour() == dosTime.getHour()) {

            System.out.println("Avez vous pris votre traitement ?repondez par p(pris)/N:");
            str = PillBox.ScannValue();
            // verfier la valeur saisie
            ansewer = "h" + str;
            if (str.equals("p")) {

              ansewer = "h" + "or";
              String value = "";
              String valString = "";

              LocalDateTime date = null;
              PillBoxHistory.put(day, "x");

            }

          }

          if (maintenant.getHour() > dosTime.getHour()) {
            System.out.println("Avez vous pris votre traitement ?rpeondez par o/N:");

            str = PillBox.ScannValue();
            if (str.equals("o")) {

              // ne jamais modifier quant on est entraint de parcourir une maps sinon risque
              // de ConcurrentModificationException

              ansewer = "h" + "or";
              PillBoxHistory.put(day, "x");

            } else {
              // petit timer et rappel pour la prise du traitement
              int i = 0;
              while (i < 3 && str.equals("N")) {
                str = PillBox.ScannValue();
                i++;

              }

              // fin des rappels
              if (i == 3 && str.equals("N")) {

                ansewer = "h" + "o";

              } else {
                ansewer = "h" + "or";
                PillBoxHistory.put(day, "x");

              }

            }

          }
        } else {
          System.out.println("il est trop tot pour prendre le traitement !!Reessayer plus tard");
          System.out.println("heure de prise :" + dosTime);
          System.out.println("heure actuelle :" + maintenant);
          System.exit(0);
        }
        if (PillBox.isAccepted(ansewer)) {

          System.out.println("sequence enregistrée avec succes!!");
          System.out.println(ansewer);
          day = it.next();
          hasNext = it.hasNext();

        } else {
          System.out.println(ansewer);
          System.out.println("sequence de reponses non acceptée !!");

        }
        // ecrire les mis a jours ddu map dans le file
        // TODO ne pas oublier de verifier Dimanche si le clean marche bien
        cleanPillBoxHistory(PillBoxHistory);
        writePillBoxHistory(PillBoxHistory);

      } else {
        if (medicationIstaken(day, PillBoxHistory)) {
          System.out.println("le medicament est deja pris pour aujourd' hui.à demain! ");
        }

        day = it.next();
        hasNext = it.hasNext();
      }

    }
    cleanPillBoxHistory(PillBoxHistory);
    String[] jours = new String[7];
    String[] medicaments = {};
    readPillboxHistory("PillBoxHistory.txt", dosingdayMap, PillBoxHistory);
    for (LocalDateTime elt : dosingdayMap.keySet()) {
      medicaments = Arrays.copyOf(medicaments, medicaments.length + 1);
      medicaments[medicaments.length - 1] = dosingdayMap.get(elt);
    }

    PrintPillBox printPillBox = new PrintPillBox(medicaments);

  }

}
