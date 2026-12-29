package com.google.firebase.auth;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p000firebaseauthapi.zzwg;
import com.google.firebase.auth.internal.c0;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class w implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ FirebaseAuth f8027a;

    w(FirebaseAuth firebaseAuth) {
        this.f8027a = firebaseAuth;
    }

    @Override // com.google.firebase.auth.internal.g0
    public final void a(zzwg zzwgVar, FirebaseUser firebaseUser) {
        this.f8027a.o(firebaseUser, zzwgVar, true, true);
    }

    @Override // com.google.firebase.auth.internal.k
    public final void j(Status status) {
        int iX1 = status.X1();
        if (iX1 == 17011 || iX1 == 17021 || iX1 == 17005) {
            this.f8027a.i();
        }
    }
}
