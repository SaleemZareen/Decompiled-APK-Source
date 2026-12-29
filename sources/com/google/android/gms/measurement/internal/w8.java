package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class w8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.util.f f7129a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f7130b;

    public w8(com.google.android.gms.common.util.f fVar) {
        com.google.android.gms.common.internal.p.k(fVar);
        this.f7129a = fVar;
    }

    public final void a() {
        this.f7130b = this.f7129a.b();
    }

    public final void b() {
        this.f7130b = 0L;
    }

    public final boolean c(long j) {
        return this.f7130b == 0 || this.f7129a.b() - this.f7130b >= 3600000;
    }
}
