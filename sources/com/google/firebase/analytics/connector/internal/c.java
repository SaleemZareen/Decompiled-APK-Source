package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@18.0.2 */
/* JADX INFO: loaded from: classes.dex */
final class c implements com.google.android.gms.measurement.a.a.InterfaceC0181a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ d f7918a;

    public c(d dVar) {
        this.f7918a = dVar;
    }

    @Override // com.google.android.gms.measurement.internal.q5
    public final void a(String str, String str2, Bundle bundle, long j) {
        if (this.f7918a.f7919a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", b.i(str2));
            this.f7918a.f7920b.a(2, bundle2);
        }
    }
}
