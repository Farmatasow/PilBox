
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
      File F = new File("PillBoxHistory.txt");
      try {
        FileWriter writer = new FileWriter(F);
        writer.close();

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
  private static void readPillboxHistory(String file, Map<LocalDateTime, Medication> dosingdayMap,
      Map<DayOfWeek, String> PillBoxHistory) {
    try (BufferedReader bReader = new BufferedReader(
        new InputStreamReader(new FileInputStream(file), "UTF-8"))) {

      String line;

      while ((line = bReader.readLine()) != null) {

        String[] tab = line.split(":");

        DayOfWeek day = DayOfWeek.valueOf(tab[0].trim());
        String medicament = tab[1];
        String prescribedDoseString = "";
        PillBoxHistory.put(day, medicament);

        String value = "";
        String valString = "";

        LocalDateTime date = null;
        for (LocalDateTime elt : dosingdayMap.keySet()) {
          if (elt.getDayOfWeek() == day) {
            value = "x";
            date = elt;
            valString = dosingdayMap.get(elt).getName();

          }

        }
        dosingdayMap.put(date, new Medication(medicament, prescribedDoseString));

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
    LocalDateTime date1=LocalDateTime.now();
    LocalDateTime date2 = LocalDateTime.of(date1.getYear(),date1.getMonth() , date1.getMonthValue(), 23, 49, 59);
    if (PillBoxHistory.containsKey(DayOfWeek.SUNDAY) && LocalDateTime.now().isEqual((LocalDateTime.now().with(DayOfWeek.SUNDAY)))) {

      PillBoxHistory.clear();

    }
    // suppression du contenue du file
  }

  public static void main(String[] args) throws InterruptedException, IOException {

    LocalDateTime maintenant = LocalDateTime.now();
    maintenant.getHour();
    PilulierD PillBox;
    PillBox = new PilulierD("/utils/PillBoxDeterministe.json");

    Map<DayOfWeek, String> PillBoxHistory;
    PillBoxHistory = new HashMap<>();
    // ajout des horaires de prise de chaque jours
    PillBoxConfiguration configure = new PillBoxConfiguration();
    Map<DayOfWeek, LocalDateTime> dosingTimeMap = new LinkedHashMap<>();
    Map<LocalDateTime, Medication> dosingdayMap = new LinkedHashMap<>();
    dosingTimeMap = configure.getDayMap();
    dosingdayMap = configure.getdosMap();

    // remplire le pulluier

    System.out.println("Jours et horaire de prises:");
    // Affichage des horraires de prises et ajout de mediament au pilulier
    for (DayOfWeek elt : dosingTimeMap.keySet()) {
      System.out.println(elt + " : " + dosingTimeMap.get(elt));
    }
    // fill the PillBox
    System.out.println("medicament et date de prise");
    for (LocalDateTime elt : dosingdayMap.keySet()) {
      System.out.println(elt + " : " + dosingdayMap.get(elt).getName());
      PillBox.addMedications(elt.getDayOfWeek(), dosingdayMap.get(elt), maintenant);
    }

    String ansewer = "";
    String str = "";
    boolean hasNext = true;
    Iterator<DayOfWeek> it = dosingTimeMap.keySet().iterator();
    readPillboxHistory("PillBoxHistory.txt", dosingdayMap, PillBoxHistory);
    // jour ur j et medicament non encore pris pour ce jour
    // TODO essayer de changer la condition pour que daans configure.txt il est y
    // est plusieur jours enregistrer
    if (!(medicationIstaken(maintenant.getDayOfWeek(), PillBoxHistory))) {
      System.out.println(maintenant.getDayOfWeek());

      System.out.println("Hi! today it's " + maintenant.getDayOfWeek());
      LocalDateTime dosTime = dosingTimeMap.get((maintenant.getDayOfWeek()));
     System.out.println(dosingTimeMap.get(DayOfWeek.TUESDAY));
      // recuperer le champs heures
      System.out.println("your medication time is :" + dosTime.getHour() + ":" + dosTime.getMinute());

      maintenant = LocalDateTime.now();
      System.out.println("  now it's:" + maintenant.getHour() + ":" + maintenant.getMinute());

      if ((maintenant.getHour() >= dosTime.getHour())) {
        // PillBox.OpenBox(day);
        if (maintenant.getHour() == dosTime.getHour()) {
          System.out.println("Vous etes à l'heure.");
          System.out.println("Avez vous pris votre traitement ?repondez par p(pris)/N:");
          str = PillBox.ScannValue();
          // verfier la valeur saisie
          ansewer = "h" + str;
          if (str.equals("p")) {

            ansewer = "h" + "or";
            String value = "";
            String valString = "";

            LocalDateTime date = null;
            PillBoxHistory.put(maintenant.getDayOfWeek(), "x");

          }

        }

        if (maintenant.getHour() > dosTime.getHour()) {
          System.out.println("L'heure de prise est passée!");
          System.out.println("Avez vous pris votre traitement ?rpeondez par o(oui)/N(non):");

          str = PillBox.ScannValue();
          if (str.equals("o")) {

            // ne jamais modifier quant on est entraint de parcourir une maps sinon risque
            // de ConcurrentModificationException

            ansewer = "h" + "or";
            PillBoxHistory.put(maintenant.getDayOfWeek(), "x");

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
              PillBoxHistory.put(maintenant.getDayOfWeek(), "x");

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
       

      } else {
        System.out.println(ansewer);
        System.out.println("sequence de reponses non acceptée !!");

      }
      // ecrire les mis a jours ddu map dans le file
      // TODO ne pas oublier de verifier Dimanche si le clean marche bien

      writePillBoxHistory(PillBoxHistory);

    } else {
      if (medicationIstaken(maintenant.getDayOfWeek(), PillBoxHistory)) {
        System.out.println("le medicament est deja pris pour aujourd' hui.à demain! ");
      }
    
    }

    String[] jours = new String[7];
    String[] medicaments = {};
    readPillboxHistory("PillBoxHistory.txt", dosingdayMap, PillBoxHistory);
    for (LocalDateTime elt : dosingdayMap.keySet()) {
      medicaments = Arrays.copyOf(medicaments, medicaments.length + 1);
      medicaments[medicaments.length - 1] = dosingdayMap.get(elt).getName();
    }
    System.out.println(PillBoxHistory.get(DayOfWeek.SUNDAY));

    System.out.println(configure.getMedications());
    PrintPillBox printPillBox = new PrintPillBox(medicaments, configure.getMedications());
    cleanPillBoxHistory(PillBoxHistory);
    System.out.println(PillBoxHistory.get(DayOfWeek.SUNDAY));
    writePillBoxHistory(PillBoxHistory);
    System.out.println(PillBoxHistory.get(DayOfWeek.SUNDAY));

  }

}
