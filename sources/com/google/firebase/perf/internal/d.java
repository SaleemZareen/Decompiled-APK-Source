package com.google.firebase.perf.internal;

/* JADX INFO: compiled from: FirebasePerfGaugeMetricValidator.java */
/* JADX INFO: loaded from: classes.dex */
final class d extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.perf.i.g f9449a;

    d(com.google.firebase.perf.i.g gVar) {
        this.f9449a = gVar;
    }

    @Override // com.google.firebase.perf.internal.j
    public boolean c() {
        return this.f9449a.e0() && (this.f9449a.a0() > 0 || this.f9449a.Z() > 0 || (this.f9449a.d0() && this.f9449a.c0().W()));
    }
}
