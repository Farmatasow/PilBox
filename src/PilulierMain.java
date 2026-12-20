
import java.io.File;
import java.io.IOException;
import java.io.*;
import java.text.Format;
import java.time.*;
import java.util.*;
import utils.PillBoxConfiguration;

import utils.*;
import automates.pililuerDeterministe.PilulierD;

public class PilulierMain {

  public static void main(String[] args) throws InterruptedException, FileNotFoundException {
    


    LocalDateTime maintenant = LocalDateTime.now();
    maintenant.getHour();
    PilulierD PillBox;
    Map<DayOfWeek, String> PillBoxHistory;
    // ajout des horaires de prise de chaque jours

    Map<DayOfWeek, LocalDateTime> dosingTimeMap = new LinkedHashMap<>();
    Map<String, LocalDateTime> dosingdayMap = new LinkedHashMap<>();
    
    PillBox = new PilulierD("/home/farmata-sall/ProjetPerso/Perso/src/PillBoxDeterministe.json");
    PillBoxConfiguration configure = new PillBoxConfiguration();
    // remplire  le pulluier
    
    dosingTimeMap = configure.getDayMap();
    dosingdayMap=configure.getdosMap();
 
    System.out.println("Jours et horaire de prises:");
    // Affichage des horraires de prises et ajout de mediament au pilulier
    for (DayOfWeek elt : dosingTimeMap.keySet()) {
      System.out.println(elt + " : " + dosingTimeMap.get(elt));
    }
    System.out.println("medicament et date de prise");
   for (String elt : dosingdayMap.keySet()) {
      System.out.println(elt + " : " + dosingdayMap.get(elt));
       PillBox.addMedications(dosingdayMap.get(elt).getDayOfWeek(), new Medication(elt), maintenant);
    }
    // mis a jour de pillBohistory

    PillBoxHistory = new HashMap<>();
    String ansewer = "";
    String str = "";
    DayOfWeek day = DayOfWeek.MONDAY;
    Iterator<DayOfWeek> it = dosingTimeMap.keySet().iterator();
    while (it.hasNext()) {
//supprimer le medicament du pillulier si il est deja pris
      System.out.println(day);

      

      if (dosingTimeMap.get(day).getDayOfMonth() == maintenant.getDayOfMonth()) {
       
        LocalDateTime dosTime = dosingTimeMap.get(day);
        System.out.println(day);
        
        // recuperer le champs heures
        System.out.println(dosTime);

        maintenant = LocalDateTime.now();
        System.out.println("heure actuelle :");

        System.out.println(maintenant);

        if ((maintenant.getHour() >= dosTime.getHour())) {
             PillBox.OpenBox(day);
          if (maintenant.getHour() == dosTime.getHour()) {
            
            System.out.println("Avez vous pris votre traitement ?rpeondez par p/N:");

            str = PillBox.ScannValue();
            // verfier la valeur saisie
            ansewer = "h" + str;

            PillBoxHistory.put(day, ansewer);
          }

          if (maintenant.getHour() > dosTime.getHour()) {
            System.out.println("Avez vous pris votre traitement ?rpeondez par o/N:");

            str = PillBox.ScannValue();
            if (str.equals("O")) {
              ansewer =  "h" + "OR";
              PillBoxHistory.put(day, ansewer);

            } else {
              // petit timer
              int i = 0;
              while (i < 3 && str.equals("N")) {
                str = PillBox.ScannValue();
                i++;

              }

              // fin des rappels
              if (i == 3 && str.equals("N")) {

                ansewer =  "h" + "O";
                PillBoxHistory.put(day, ansewer);
              } else {
                ansewer =   "h" + "OR";
                PillBoxHistory.put(day, ansewer);

              }


            }

          }
        }

         if (PillBox.isAccepted(ansewer) ){

      System.out.println("sequence enregistrée avec succes!!");
      day = it.next();

    } else {
      System.out.println(ansewer);

    
    
    }
   

        System.out.println("historysequence  :");

        System.out.println(ansewer);

      }
      else{
        day =it.next() ;
      }
      
    }

  
      


  }

}
