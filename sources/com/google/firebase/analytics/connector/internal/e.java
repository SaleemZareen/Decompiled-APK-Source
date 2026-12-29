package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class e implements com.google.android.gms.measurement.a.a.InterfaceC0181a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ f f7923a;

    public e(f fVar) {
        this.f7923a = fVar;
    }

    @Override // com.google.android.gms.measurement.internal.q5
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (str == null || str.equals("crash") || !b.c(str2)) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str2);
        bundle2.putLong("timestampInMillis", j);
        bundle2.putBundle("params", bundle);
        this.f7923a.f7924a.a(3, bundle2);
    }
}
