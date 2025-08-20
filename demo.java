import java.time.*;  
class FindDay {  
  public static void main(String[] args) {  
    LocalDate d = LocalDate.of(2012, 10, 5);  
    System.out.println(d.getDayOfWeek());  
  }  
}
