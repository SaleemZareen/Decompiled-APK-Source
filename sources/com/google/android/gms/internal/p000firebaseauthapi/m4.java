package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class m4 extends d2<g8> {
    public m4() {
        super(g8.class, new l4(w1.class));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final String b() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPublicKey";
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b9 c() {
        return b9.ASYMMETRIC_PUBLIC;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ t d(bm bmVar) throws zzzw {
        return g8.C(bmVar, qm.a());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ void e(t tVar) throws GeneralSecurityException {
        g8 g8Var = (g8) tVar;
        dc.b(g8Var.y(), 0);
        u4.a(g8Var.z());
    }
}
