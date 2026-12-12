package utils;

import java.time.DayOfWeek;

public class Box {
   private Medication medication=null  ;
   private DayOfWeek day;
   public Box(DayOfWeek day){
    this.medication=medication ;
    this.day=day ;
   }
   public void addMedication (Medication m){
    this.medication=m ;

   }
   public void addDay(DayOfWeek d){this.day=d ;

   }
   public DayOfWeek getDayOfWeeks(){
      return this.day ;
   }
}
