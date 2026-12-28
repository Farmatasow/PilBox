package pillBox;

import java.io.*;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.*;

/**
 * this class Alllow to configure the the medication on configure.txt
 * PillBoxConfiguration
 */
public class PillBoxConfiguration {

    // permet dentrer les horaire de prises et le traitement a prendre les donnes
    // son stockes dans un fichier
    private Map<LocalDateTime, Medication> dosTimeMap = new LinkedHashMap<>();
    private Map<DayOfWeek, LocalDateTime> dosdayMap = new LinkedHashMap<>();
    private List<Medication> medications = new ArrayList<>();
    private File F = new File("configuration.txt");

    public PillBoxConfiguration() throws IOException {
        this.configure();

    }

    /**
     * this method allow to configure the pillBox ;save the day of the week ,the
     * medicament of every single day in a file
     * 
     * @throws IOException
     */
    private void configure() throws IOException {

        //
        if (!F.exists()) {
            System.out.println("c'est parti pour la configuration");

            System.out.println(
                    "veuillez entrer la date du premier lundi de prise de prise Au format jj/MM/AAAA HH:mm :");
            String timeString = ScannValue();
            DateTimeFormatter formatDateHeure = DateTimeFormatter.ofPattern("dd/MM/uuuu HH:mm")
                    .withResolverStyle(ResolverStyle.STRICT);
            LocalDateTime dateHeure = LocalDateTime.parse(timeString, formatDateHeure);
            dosdayMap.put(dateHeure.getDayOfWeek(), dateHeure);
            System.out.println("veuillez entrer le nom du medicament du jour 1");
            String str = ScannValue();
            System.out.println("veuillez entrer la posologie du medicament");
            String str2 = ScannValue();
            medications.add(new Medication(str, str2));
            dosTimeMap.put(dateHeure, new Medication(str, str2));
            System.out.println(dateHeure.getDayOfWeek());

            for (int i = 2; i < 8; i++) {
                System.out.println("veuillez entrer le nom du medicament du jour " + i + " :");

                str = ScannValue();
                System.out.println("veuillez entrer la posologie du medicament");
             str2 = ScannValue();
             
                dateHeure = dateHeure.plusDays(1);

                dosTimeMap.put(dateHeure, new Medication(str, str2));

                dosdayMap.put(dateHeure.getDayOfWeek(), dateHeure);

            }
            writeFile();

        } else {
            System.out.println("Le systeme est déja configuré");
            readFile();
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
    public Map<LocalDateTime, Medication> getdosMap() {

        return dosTimeMap

        ;
    }

    public void replaceValue(String value) {
    }

    /*
     * cette methode permet de lire le fichier de configuration et de recuperer
     */
    private void readFile() {
        try (BufferedReader bReader = new BufferedReader(
                new InputStreamReader(new FileInputStream(F), "UTF-8"))) {

            String line;

            while ((line = bReader.readLine()) != null) {

                String[] tab = line.split(";");

                LocalDateTime date = LocalDateTime.parse(tab[0]);
                String medicament = tab[1];
                String PrescribedDose = tab[2];
                dosTimeMap.put(date, new Medication(medicament, PrescribedDose));
                dosdayMap.put(date.getDayOfWeek(), date);
                medications.add(new Medication(medicament, PrescribedDose));
            }

        } catch (IOException e) {

            e.printStackTrace();
        }
        // recuperation des donnees deja configure
        String line = null;

    }

    /**
     * this method allow to write on configure.txt the content of dosingtimemap
     * 
     * @throws IOException
     */
    private void writeFile() throws IOException {

        try {
            F.createNewFile();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        FileWriter writer;
        writer = new FileWriter(F);

        try {
            writer = new FileWriter(F);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        BufferedWriter bufWriter = new BufferedWriter(writer);
        for (Map.Entry<LocalDateTime, Medication> entry : dosTimeMap.entrySet()) {
            try {
                bufWriter.write(
                        entry.getKey() + ";" + entry.getValue().getName() + ";" + entry.getValue().getPrescribedDose());
            } catch (IOException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            bufWriter.newLine();
        }
        bufWriter.close();
    }

    public List<Medication> getMedications() {
        return this.medications;
    }

}