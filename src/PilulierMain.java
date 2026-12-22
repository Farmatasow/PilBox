
import java.io.*;
import java.text.Format;
import java.time.*;
import java.util.*;

import utils.*;
import automates.pililuerDeterministe.PilulierD;
import pillBox.*;

public class PilulierMain {

  public static void main(String[] args) throws InterruptedException, FileNotFoundException {

    LocalDateTime maintenant = LocalDateTime.now();
    maintenant.getHour();
    PilulierD PillBox;
    Map<DayOfWeek, String> PillBoxHistory;
    // ajout des horaires de prise de chaque jours

    Map<DayOfWeek, LocalDateTime> dosingTimeMap = new LinkedHashMap<>();
    Map<LocalDateTime, String> dosingdayMap = new LinkedHashMap<>();

    PillBox = new PilulierD("/home/farmata-sall/ProjetPerso/Perso/src//utils/PillBoxDeterministe.json");
    PillBoxConfiguration configure = new PillBoxConfiguration();
    // remplire le pulluier

    dosingTimeMap = configure.getDayMap();
    dosingdayMap = configure.getdosMap();

    System.out.println("Jours et horaire de prises:");
    // Affichage des horraires de prises et ajout de mediament au pilulier
    for (DayOfWeek elt : dosingTimeMap.keySet()) {
      System.out.println(elt + " : " + dosingTimeMap.get(elt));
    }
    System.out.println("medicament et date de prise");
    for (LocalDateTime elt : dosingdayMap.keySet()) {
      System.out.println(elt + " : " + dosingdayMap.get(elt));
     // PillBox.addMedications(dosingdayMap.get(elt).getDayOfWeek(), new Medication(elt), maintenant);
    }
    // mis a jour de pillBohistory

    PillBoxHistory = new HashMap<>();
    String ansewer = "";
    String str = "";
    boolean hasNext = true;
    Iterator<DayOfWeek> it = dosingTimeMap.keySet().iterator();
    DayOfWeek day = it.next();
    while (hasNext) {
      // supprimer le medicament du pillulier si il est deja pris
      System.out.println(day);

      if (dosingTimeMap.get(day).getDayOfMonth() == maintenant.getDayOfMonth()) {

        LocalDateTime dosTime = dosingTimeMap.get(day);

        // recuperer le champs heures
        System.out.println("heure de prise :" + dosTime);

        maintenant = LocalDateTime.now();
        System.out.println("heure actuelle :" + maintenant);

        if ((maintenant.getHour() >= dosTime.getHour())) {
          //PillBox.OpenBox(day);
          if (maintenant.getHour() == dosTime.getHour()) {

            System.out.println("Avez vous pris votre traitement ?repondez par p(pris)/N:");
            if (str.equals("p")) {

              ansewer = "h" + "or";
              PillBoxHistory.put(day, ansewer);
            }
            str = PillBox.ScannValue();
            // verfier la valeur saisie
            ansewer = "h" + str;

            PillBoxHistory.put(day, ansewer);
          }

          if (maintenant.getHour() > dosTime.getHour()) {
            System.out.println("Avez vous pris votre traitement ?rpeondez par o/N:");

            str = PillBox.ScannValue();
            if (str.equals("o")) {
              String value = "";
              String valString = "";

              LocalDateTime date = null;
              for (LocalDateTime elt : dosingdayMap.keySet()) {
                if (elt.getDayOfWeek() == day) {
                  value = "x";
                  date = elt ;
                  valString = dosingdayMap.get(elt);
                  System.out.println("x :" + dosingdayMap.get("x"));

                }

              }
              dosingdayMap.put(date, value);
              // ne jamais modifier quant on est entraint de parcourir une maps sinon risque
              // de ConcurrentModificationException
              dosingdayMap.remove(valString);

              ansewer = "h" + "or";
              PillBoxHistory.put(day, ansewer);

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
                PillBoxHistory.put(day, ansewer);
              } else {
                ansewer = "h" + "or";
                PillBoxHistory.put(day, ansewer);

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

      } else {
        day = it.next();
        hasNext = it.hasNext();
      }

    }
    String[] jours = new String[7];
    String[] medicaments = {};
    for (LocalDateTime elt : dosingdayMap.keySet()) {
      medicaments = Arrays.copyOf(medicaments, medicaments.length + 1);
      medicaments[medicaments.length - 1] = dosingdayMap.get(elt);
    }
    ;
    PrintPillBox printPillBox = new PrintPillBox(medicaments);

  }

}
