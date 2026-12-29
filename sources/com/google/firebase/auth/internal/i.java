package com.google.firebase.auth.internal;

import com.google.firebase.auth.FirebaseAuth;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class i implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f7969f;
    final /* synthetic */ j g;

    i(j jVar, String str) {
        this.g = jVar;
        com.google.android.gms.common.internal.p.g(str);
        this.f7969f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(com.google.firebase.c.k(this.f7969f));
        if (firebaseAuth.c() != null) {
            com.google.android.gms.tasks.j<com.google.firebase.auth.c> jVarB = firebaseAuth.b(true);
            j.h.g("Token refreshing started", new Object[0]);
            jVarB.e(new h(this));
        }
    }
}
