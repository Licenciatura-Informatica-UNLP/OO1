package ar.edu.unlp.info.oo1.jobScheduler;

import java.util.List;

public class MostEffort implements Policyable {
	public JobDescription next(List<JobDescription>jobList) {
		return jobList.stream()
                .max((j1,j2) -> Double.compare(j1.getEffort(), j2.getEffort()))
                .orElse(null);
	}
}
