package com.google.firebase.perf.h;

import com.google.firebase.perf.i.m;

/* JADX INFO: compiled from: TransportManager.java */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f9415f;
    private final m g;
    private final com.google.firebase.perf.i.d h;

    private h(k kVar, m mVar, com.google.firebase.perf.i.d dVar) {
        this.f9415f = kVar;
        this.g = mVar;
        this.h = dVar;
    }

    public static Runnable a(k kVar, m mVar, com.google.firebase.perf.i.d dVar) {
        return new h(kVar, mVar, dVar);
    }

    @Override // java.lang.Runnable
    public void run() {
        k.q(this.f9415f, this.g, this.h);
    }
}
