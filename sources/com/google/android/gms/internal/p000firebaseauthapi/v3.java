package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class v3 extends d2<m7> {
    v3() {
        super(m7.class, new t3(r1.class));
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final String b() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b9 c() {
        return b9.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ t d(bm bmVar) throws zzzw {
        return m7.A(bmVar, qm.a());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ void e(t tVar) throws GeneralSecurityException {
        m7 m7Var = (m7) tVar;
        dc.b(m7Var.y(), 0);
        if (m7Var.z().d() != 32) {
            throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b2<p7, m7> i() {
        return new u3(this, p7.class);
    }
}
