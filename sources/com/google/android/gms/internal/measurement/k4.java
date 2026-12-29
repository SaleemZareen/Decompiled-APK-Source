package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class k4 extends h4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j4 f6361a = new j4();

    k4() {
    }

    @Override // com.google.android.gms.internal.measurement.h4
    public final void a(Throwable th, Throwable th2) {
        if (th2 == th) {
            throw new IllegalArgumentException("Self suppression is not allowed.", th2);
        }
        this.f6361a.a(th, true).add(th2);
    }
}
