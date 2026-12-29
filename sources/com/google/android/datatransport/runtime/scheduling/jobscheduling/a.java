package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;

/* JADX INFO: compiled from: AlarmManagerScheduler.java */
/* JADX INFO: loaded from: classes.dex */
public class a implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.d.a.a.i.x.j.c f4578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AlarmManager f4579c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f4580d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b.d.a.a.i.y.a f4581e;

    public a(Context context, b.d.a.a.i.x.j.c cVar, b.d.a.a.i.y.a aVar, g gVar) {
        this(context, cVar, (AlarmManager) context.getSystemService("alarm"), aVar, gVar);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.s
    public void a(b.d.a.a.i.m mVar, int i) {
        b(mVar, i, false);
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.s
    public void b(b.d.a.a.i.m mVar, int i, boolean z) {
        Uri.Builder builder = new Uri.Builder();
        builder.appendQueryParameter("backendName", mVar.b());
        builder.appendQueryParameter("priority", String.valueOf(b.d.a.a.i.z.a.a(mVar.d())));
        if (mVar.c() != null) {
            builder.appendQueryParameter("extras", Base64.encodeToString(mVar.c(), 0));
        }
        Intent intent = new Intent(this.f4577a, (Class<?>) AlarmManagerSchedulerBroadcastReceiver.class);
        intent.setData(builder.build());
        intent.putExtra("attemptNumber", i);
        if (!z && c(intent)) {
            b.d.a.a.i.v.a.a("AlarmManagerScheduler", "Upload for context %s is already scheduled. Returning...", mVar);
            return;
        }
        long jZ0 = this.f4578b.Z0(mVar);
        long jG = this.f4580d.g(mVar.d(), jZ0, i);
        b.d.a.a.i.v.a.b("AlarmManagerScheduler", "Scheduling upload for context %s in %dms(Backend next call timestamp %d). Attempt %d", mVar, Long.valueOf(jG), Long.valueOf(jZ0), Integer.valueOf(i));
        this.f4579c.set(3, this.f4581e.a() + jG, PendingIntent.getBroadcast(this.f4577a, 0, intent, 0));
    }

    boolean c(Intent intent) {
        return PendingIntent.getBroadcast(this.f4577a, 0, intent, 536870912) != null;
    }

    a(Context context, b.d.a.a.i.x.j.c cVar, AlarmManager alarmManager, b.d.a.a.i.y.a aVar, g gVar) {
        this.f4577a = context;
        this.f4578b = cVar;
        this.f4579c = alarmManager;
        this.f4581e = aVar;
        this.f4580d = gVar;
    }
}
