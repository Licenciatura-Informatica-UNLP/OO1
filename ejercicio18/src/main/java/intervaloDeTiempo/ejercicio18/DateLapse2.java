package intervaloDeTiempo.ejercicio18;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class DateLapse2 {
	LocalDate from;
	int sizeInDays;
	public DateLapse2(LocalDate from, int sizeInDays) {
		this.from = from;
		this.sizeInDays = sizeInDays;
	}
	public LocalDate getFrom() {
		return from;
	}
	public LocalDate getTo() {
		return from.plusDays(sizeInDays);
	}
	public int sizeInDays() {
		return sizeInDays;
	}
	public boolean includesDate(LocalDate other) {
		return other.isAfter(from) && other.isBefore(getTo()) || other.isEqual(from) || other.isEqual(getTo());
	}
}
