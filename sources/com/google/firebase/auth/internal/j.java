package com.google.firebase.auth.internal;

import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.internal.p000firebaseauthapi.n9;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    private static final com.google.android.gms.common.j.a h = new com.google.android.gms.common.j.a("TokenRefresher", "FirebaseAuth:");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.c f7975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile long f7976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile long f7977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f7978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final HandlerThread f7979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Handler f7980f;
    final Runnable g;

    public j(com.google.firebase.c cVar) {
        h.g("Initializing TokenRefresher", new Object[0]);
        com.google.android.gms.common.internal.p.k(cVar);
        com.google.firebase.c cVar2 = cVar;
        this.f7975a = cVar2;
        HandlerThread handlerThread = new HandlerThread("TokenRefresher", 10);
        this.f7979e = handlerThread;
        handlerThread.start();
        this.f7980f = new n9(handlerThread.getLooper());
        this.g = new i(this, cVar2.l());
        this.f7978d = 300000L;
    }

    public final void a() {
        com.google.android.gms.common.j.a aVar = h;
        long j = this.f7976b;
        long j2 = this.f7978d;
        StringBuilder sb = new StringBuilder(43);
        sb.append("Scheduling refresh for ");
        sb.append(j - j2);
        aVar.g(sb.toString(), new Object[0]);
        c();
        this.f7977c = Math.max((this.f7976b - com.google.android.gms.common.util.i.d().a()) - this.f7978d, 0L) / 1000;
        this.f7980f.postDelayed(this.g, this.f7977c * 1000);
    }

    final void b() {
        long j;
        int i = (int) this.f7977c;
        if (i == 30 || i == 60 || i == 120 || i == 240 || i == 480) {
            long j2 = this.f7977c;
            j = j2 + j2;
        } else {
            j = i != 960 ? 30L : 960L;
        }
        this.f7977c = j;
        this.f7976b = com.google.android.gms.common.util.i.d().a() + (this.f7977c * 1000);
        com.google.android.gms.common.j.a aVar = h;
        long j3 = this.f7976b;
        StringBuilder sb = new StringBuilder(43);
        sb.append("Scheduling refresh for ");
        sb.append(j3);
        aVar.g(sb.toString(), new Object[0]);
        this.f7980f.postDelayed(this.g, this.f7977c * 1000);
    }

    public final void c() {
        this.f7980f.removeCallbacks(this.g);
    }
}
