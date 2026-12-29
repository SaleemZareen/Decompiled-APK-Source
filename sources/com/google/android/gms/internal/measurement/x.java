package com.google.android.gms.internal.measurement;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class x extends qc {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.gms.measurement.internal.q5 f6498f;

    x(com.google.android.gms.measurement.internal.q5 q5Var) {
        this.f6498f = q5Var;
    }

    @Override // com.google.android.gms.internal.measurement.rc
    public final void s0(String str, String str2, Bundle bundle, long j) {
        this.f6498f.a(str, str2, bundle, j);
    }

    @Override // com.google.android.gms.internal.measurement.rc
    public final int zze() {
        return System.identityHashCode(this.f6498f);
    }
}
