package plataformaDeStreaming.ejercicio34FinalBoss;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class DateLapse {
	LocalDate from;
	LocalDate to;
	public DateLapse(LocalDate from, LocalDate to) {
		this.from = from;
		this.to = to;
	}
	public LocalDate getFrom() {
		return from;
	}
	public LocalDate getTo() {
		return to;
	}
	public int sizeInDays() {
		Period p = from.until(to);
		return p.getDays();
	}
	public boolean includesDate(LocalDate other) {
		return other.isAfter(from) && other.isBefore(to) || other.isEqual(from) || other.isEqual(to);
	}
}
