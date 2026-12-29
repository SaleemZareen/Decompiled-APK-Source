package com.google.android.gms.internal.p000firebaseauthapi;

import com.google.firebase.auth.PhoneAuthProvider$ForceResendingToken;
import com.google.firebase.auth.f;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class ii implements oi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f5913a;

    ii(ni niVar, String str) {
        this.f5913a = str;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.oi
    public final void a(f fVar, Object... objArr) {
        fVar.b(this.f5913a, PhoneAuthProvider$ForceResendingToken.W1());
    }
}
