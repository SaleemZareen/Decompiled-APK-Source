package com.google.firebase.auth.internal;

import com.google.firebase.FirebaseNetworkException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class h implements com.google.android.gms.tasks.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ i f7968a;

    h(i iVar) {
        this.f7968a = iVar;
    }

    @Override // com.google.android.gms.tasks.f
    public final void c(Exception exc) {
        if (exc instanceof FirebaseNetworkException) {
            j.h.g("Failure to refresh token; scheduling refresh after failure", new Object[0]);
            this.f7968a.g.b();
        }
    }
}
