package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class g5 extends d2<s5> {
    g5() {
        super(s5.class, new e5(j2.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(y5 y5Var) throws GeneralSecurityException {
        if (y5Var.y() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (y5Var.y() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void m(int i) throws GeneralSecurityException {
        if (i != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final String b() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b9 c() {
        return b9.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ t d(bm bmVar) throws zzzw {
        return s5.B(bmVar, qm.a());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ void e(t tVar) throws GeneralSecurityException {
        s5 s5Var = (s5) tVar;
        dc.b(s5Var.y(), 0);
        m(s5Var.z().d());
        l(s5Var.A());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b2<v5, s5> i() {
        return new f5(this, v5.class);
    }
}
