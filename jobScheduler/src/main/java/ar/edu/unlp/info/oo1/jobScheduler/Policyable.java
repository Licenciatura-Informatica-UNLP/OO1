package ar.edu.unlp.info.oo1.jobScheduler;

import java.util.List;

public interface Policyable {
	public JobDescription next(List<JobDescription>jobList);
}
