package day9;
import java.time.*;
import java.time.format.*;
public class formatedate {

	public static void main(String[] args) {
		LocalDate date=LocalDate.now();
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MMM/yyyy");
		System.out.println(date.format(f));
		
	}

}
