package ar.edu.unlp.info.oo1.jobScheduler;

import java.util.List;

public class FIFO implements Policyable {
	public JobDescription next(List<JobDescription> jobList) {
		return jobList.get(0);
	}
}
