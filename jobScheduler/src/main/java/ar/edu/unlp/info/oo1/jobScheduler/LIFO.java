package ar.edu.unlp.info.oo1.jobScheduler;

import java.util.List;

public class LIFO implements Policyable {
	public JobDescription next(List<JobDescription>jobList) {
		return jobList.get(jobList.size() - 1);
	}
}
