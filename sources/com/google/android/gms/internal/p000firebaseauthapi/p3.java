package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class p3 extends d2<a7> {
    p3() {
        super(a7.class, new n3(r1.class));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final String b() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b9 c() {
        return b9.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ t d(bm bmVar) throws zzzw {
        return a7.A(bmVar, qm.a());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ void e(t tVar) throws GeneralSecurityException {
        a7 a7Var = (a7) tVar;
        dc.b(a7Var.y(), 0);
        dc.a(a7Var.z().d());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b2<d7, a7> i() {
        return new o3(this, d7.class);
    }
}
