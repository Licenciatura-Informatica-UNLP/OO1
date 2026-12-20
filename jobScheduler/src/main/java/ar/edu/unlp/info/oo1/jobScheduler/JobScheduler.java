package ar.edu.unlp.info.oo1.jobScheduler;

import java.util.ArrayList;
import java.util.List;

public class JobScheduler {
    protected List<JobDescription> jobs;
    protected Policyable policy;

    public JobScheduler () {
        this.jobs = new ArrayList<>();
        this.policy = new FIFO();
    }

    public void schedule(JobDescription job) {
        this.jobs.add(job);
    }

    public void unschedule(JobDescription job) {
        if (job != null) {
            this.jobs.remove(job);
        }
    }

    public Policyable getPolicy() {
        return this.policy; 
    }

    public List<JobDescription> getJobs(){
        return jobs;
    }

    public void setPolicy(Policyable policy) {
        this.policy = policy;
    }

    public JobDescription next() {
        JobDescription nextJob = null;
        nextJob = policy.next(this.jobs);
        this.unschedule(nextJob);
        return nextJob;
    }

}
