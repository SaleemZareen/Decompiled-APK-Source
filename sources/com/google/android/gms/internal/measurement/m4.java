package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class m4 extends h4 {
    m4() {
    }

    @Override // com.google.android.gms.internal.measurement.h4
    public final void a(Throwable th, Throwable th2) {
        th.addSuppressed(th2);
    }
}
