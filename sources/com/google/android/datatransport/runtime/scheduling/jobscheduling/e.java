package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: JobInfoScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.x.j.c f4592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f4593c;

    public e(Context context, b.d.a.a.i.x.j.c cVar, g gVar) {
        this.f4591a = context;
        this.f4592b = cVar;
        this.f4593c = gVar;
    }

    private boolean d(JobScheduler jobScheduler, int i, int i2) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i3 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i) {
                return i3 >= i2;
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.s
    public void a(b.d.a.a.i.m mVar, int i) {
        b(mVar, i, false);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.s
    public void b(b.d.a.a.i.m mVar, int i, boolean z) {
        ComponentName componentName = new ComponentName(this.f4591a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f4591a.getSystemService("jobscheduler");
        int iC = c(mVar);
        if (!z && d(jobScheduler, iC, i)) {
            b.d.a.a.i.v.a.a("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", mVar);
            return;
        }
        long jZ0 = this.f4592b.Z0(mVar);
        g gVar = this.f4593c;
        JobInfo.Builder builder = new JobInfo.Builder(iC, componentName);
        gVar.c(builder, mVar.d(), jZ0, i);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i);
        persistableBundle.putString("backendName", mVar.b());
        persistableBundle.putInt("priority", b.d.a.a.i.z.a.a(mVar.d()));
        if (mVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(mVar.c(), 0));
        }
        builder.setExtras(persistableBundle);
        b.d.a.a.i.v.a.b("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", mVar, Integer.valueOf(iC), Long.valueOf(this.f4593c.g(mVar.d(), jZ0, i)), Long.valueOf(jZ0), Integer.valueOf(i));
        jobScheduler.schedule(builder.build());
    }

    int c(b.d.a.a.i.m mVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f4591a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(mVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(b.d.a.a.i.z.a.a(mVar.d())).array());
        if (mVar.c() != null) {
            adler32.update(mVar.c());
        }
        return (int) adler32.getValue();
    }
}
