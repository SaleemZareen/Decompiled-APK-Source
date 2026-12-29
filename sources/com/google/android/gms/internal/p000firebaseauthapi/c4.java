package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class c4 extends d2<da> {
    c4() {
        super(da.class, new a4(r1.class));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final String b() {
        return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b9 c() {
        return b9.REMOTE;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ t d(bm bmVar) throws zzzw {
        return da.A(bmVar, qm.a());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ void e(t tVar) throws GeneralSecurityException {
        dc.b(((da) tVar).y(), 0);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b2<ga, da> i() {
        return new b4(this, ga.class);
    }
}
