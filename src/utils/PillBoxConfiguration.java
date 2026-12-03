package utils;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.*;

public class PillBoxConfiguration {

    // permet dentrer les horaire de prises et le traitement a prendre les donnes
    // son stockes dans un fichier 
    private Map<String, LocalDateTime> dosTimeMap = new LinkedHashMap<>();
    private Map<DayOfWeek, LocalDateTime> dosdayMap = new LinkedHashMap<>();
    private List<String> medoc =new ArrayList<>() ;
public PillBoxConfiguration() {
        this.dosdayMap = dosdayMap;
        this.dosTimeMap = dosTimeMap;
   
        this.configure();

    }
/**
 * this method alllow to configure the pillBox ;save the day of the week ,the medicament of every single day in a file
 */
        private void configure() {

                File F = new File("configuration.txt");
                if (!F.exists()) {
                    System.out.println("c'est parti pour la configuration");
                    try {
                
                        System.out.println(
                        "veuillez entrer la date du premier lundi de prise de prise Au format jj/MM/AAAA HH:mm :");
                        String timeString = ScannValue();
                        DateTimeFormatter formatDateHeure = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm")
                        .withResolverStyle(ResolverStyle.STRICT);
                        LocalDateTime dateHeure = LocalDateTime.parse(timeString, formatDateHeure);
                        dosdayMap.put(dateHeure.getDayOfWeek(), dateHeure);
                        System.out.println("veuillez entrer le nom du medicament du jour 1");
                        String str = ScannValue();
                        medoc.add(str);
                        dosTimeMap.put(str, dateHeure);
                        System.out.println(dateHeure.getDayOfWeek());
                        

                        for (int i = 2; i < 8; i++) {
                            System.out.println("veuillez entrer le nom du medicament du jour "+ i+" :");

                            str = ScannValue();
                            dateHeure = dateHeure.plusDays(1);

                             dosTimeMap.put(str, dateHeure);
                            System.out.println(dateHeure.getDayOfWeek());
                            dosdayMap.put(dateHeure.getDayOfWeek(), dateHeure);

                        }
                        F.createNewFile();
                        FileWriter writer = new FileWriter(F);
                        BufferedWriter bufWriter = new BufferedWriter(writer);
                        for (LocalDateTime d : dosTimeMap.values()) {
                            

                            bufWriter.write(d.toString());  
                            bufWriter.write(d.getDayOfWeek().toString());
                            bufWriter.newLine();
                        }
                        writer.close();

            }          catch (IOException e) {
                          // TODO Auto-generated catch block
                        e.printStackTrace();
            }
        }        else {
                    System.out.println("Le systeme est déja configuré");
                    BufferedReader bReader = null;
            
            
                    try {
                        FileWriter writer = new FileWriter(F);
                        BufferedWriter bufWriter = new BufferedWriter(writer);
                        for (LocalDateTime d : dosTimeMap.values()) {
                        System.out.println("here");

                        bufWriter.write(d.toString());  
                        bufWriter.write(d.getDayOfWeek().toString());
                        bufWriter.newLine();
                      }
            
                        bReader = new BufferedReader(new InputStreamReader(new FileInputStream(F),"UTF-8"));
            }        catch (IOException e) {
                       
                        e.printStackTrace();
            }
                      //recuperation des donnees deja configure
                        String line = null;
                        try {
                        line = bReader.readLine();
                     } catch (IOException e) {
                
                        e.printStackTrace();
                     }
                        for (String c :medoc){
                            while (line!=null ){
                            dosTimeMap.put(c,LocalDateTime.parse(line));

                }
             }
            

           }

    }

    private String ScannValue() {

        String str = "";

        Scanner sc = new Scanner(System.in);
        str = sc.nextLine();

        return str;

    }
 /**
  * 
  * @return
  */
    public Map<DayOfWeek, LocalDateTime> getDayMap() {

        return dosdayMap;
    }
    /**
  * 
  * @return
  */
    public Map<String, LocalDateTime> getdosMap() {

        return dosTimeMap;
    }
    // compare rdeux date revient pour chaque joures recuperer la l'heure faire les
    // comparaisons avec lh actuelle
    // puis au jours comment tout dabort ar comparer les aujourd'ui et celle q na si
    // je veux acce
}