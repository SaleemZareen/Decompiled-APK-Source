package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;

/* JADX INFO: compiled from: JobInfoSchedulerService.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final JobInfoSchedulerService f4594f;
    private final JobParameters g;

    private f(JobInfoSchedulerService jobInfoSchedulerService, JobParameters jobParameters) {
        this.f4594f = jobInfoSchedulerService;
        this.g = jobParameters;
    }

    public static Runnable a(JobInfoSchedulerService jobInfoSchedulerService, JobParameters jobParameters) {
        return new f(jobInfoSchedulerService, jobParameters);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f4594f.jobFinished(this.g, false);
    }
}
