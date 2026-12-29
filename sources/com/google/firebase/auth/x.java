package com.google.firebase.auth;

import com.google.android.gms.internal.p000firebaseauthapi.zzwg;
import com.google.firebase.auth.internal.g0;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
class x implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ FirebaseAuth f8028a;

    x(FirebaseAuth firebaseAuth) {
        this.f8028a = firebaseAuth;
    }

    @Override // com.google.firebase.auth.internal.g0
    public final void a(zzwg zzwgVar, FirebaseUser firebaseUser) {
        com.google.android.gms.common.internal.p.k(zzwgVar);
        com.google.android.gms.common.internal.p.k(firebaseUser);
        firebaseUser.h2(zzwgVar);
        this.f8028a.o(firebaseUser, zzwgVar, true, false);
    }
}
