package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.f;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class ji implements oi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ PhoneAuthCredential f5925a;

    ji(ni niVar, PhoneAuthCredential phoneAuthCredential) {
        this.f5925a = phoneAuthCredential;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.oi
    public final void a(f fVar, Object... objArr) {
        fVar.c(this.f5925a);
    }
}
