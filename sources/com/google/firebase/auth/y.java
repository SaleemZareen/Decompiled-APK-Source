package com.google.firebase.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000firebaseauthapi.zzwg;
import com.google.firebase.auth.internal.c0;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class y implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ FirebaseAuth f8029a;

    y(FirebaseAuth firebaseAuth) {
        this.f8029a = firebaseAuth;
    }

    @Override // com.google.firebase.auth.internal.g0
    public final void a(zzwg zzwgVar, FirebaseUser firebaseUser) {
        com.google.android.gms.common.internal.p.k(zzwgVar);
        com.google.android.gms.common.internal.p.k(firebaseUser);
        firebaseUser.h2(zzwgVar);
        this.f8029a.o(firebaseUser, zzwgVar, true, true);
    }

    @Override // com.google.firebase.auth.internal.k
    public final void j(Status status) {
        if (status.X1() == 17011 || status.X1() == 17021 || status.X1() == 17005 || status.X1() == 17091) {
            this.f8029a.i();
        }
    }
}
