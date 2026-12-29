package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;

/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        b.d.a.a.i.r.f(getApplicationContext());
        b.d.a.a.i.m.a aVarA = b.d.a.a.i.m.a();
        aVarA.b(string);
        aVarA.d(b.d.a.a.i.z.a.b(i));
        if (string2 != null) {
            aVarA.c(Base64.decode(string2, 0));
        }
        b.d.a.a.i.r.c().e().g(aVarA.a(), i2, f.a(this, jobParameters));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
