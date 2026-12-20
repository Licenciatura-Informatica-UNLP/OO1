package ar.edu.unlp.info.oo1.jobScheduler;

import java.util.List;

public class HighestPriority implements Policyable{
	public JobDescription next(List<JobDescription>jobList) {
		return jobList.stream()
                .max((j1,j2) -> Double.compare(j1.getPriority(), j2.getPriority()))
                .orElse(null);
	}
}
