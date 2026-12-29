package com.google.android.gms.cloudmessaging;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@16.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static g f4715e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f4716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f4717b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f4718c = new h(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4719d = 1;

    private g(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f4717b = scheduledExecutorService;
        this.f4716a = context.getApplicationContext();
    }

    private final synchronized int a() {
        int i;
        i = this.f4719d;
        this.f4719d = i + 1;
        return i;
    }

    public static synchronized g c(Context context) {
        if (f4715e == null) {
            f4715e = new g(context, b.d.a.c.d.e.a.a().a(1, new com.google.android.gms.common.util.r.b("MessengerIpcClient"), b.d.a.c.d.e.f.f2463b));
        }
        return f4715e;
    }

    private final synchronized <T> com.google.android.gms.tasks.j<T> e(r<T> rVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(rVar);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 9);
            sb.append("Queueing ");
            sb.append(strValueOf);
            Log.d("MessengerIpcClient", sb.toString());
        }
        if (!this.f4718c.e(rVar)) {
            h hVar = new h(this);
            this.f4718c = hVar;
            hVar.e(rVar);
        }
        return rVar.f4735b.a();
    }

    public final com.google.android.gms.tasks.j<Void> d(int i, Bundle bundle) {
        return e(new p(a(), 2, bundle));
    }

    public final com.google.android.gms.tasks.j<Bundle> f(int i, Bundle bundle) {
        return e(new t(a(), 1, bundle));
    }
}
