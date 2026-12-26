package pillBox;

import java.time.DayOfWeek;

public class Box {
   private Medication medication = null;
   private DayOfWeek day;

   public Box() {
      this.medication = null;
      this.day = day;
   }

   /**
    * allow to add an medication in the Box
    * 
    * @param m the medication to add
    */
   public void addMedication(Medication m) {
      this.medication = m;

   }

   /**
    * this method is to add the corresponding day to the Box
    * 
    * @param d the day to attribuate
    */
   public void addDay(DayOfWeek d) {
      this.day = d;

   }

   /**
    * allow to get the corresponding day of the Box
    * 
    * @return
    */
   public DayOfWeek getDayOfWeeks() {
      return this.day;
   }

}
