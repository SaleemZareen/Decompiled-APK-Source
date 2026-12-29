package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class j5 extends d2<s8> {
    public j5() {
        super(s8.class, new h5(j2.class));
    }

    public static final void k(s8 s8Var) throws GeneralSecurityException {
        dc.b(s8Var.y(), 0);
        if (s8Var.A().d() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        l(s8Var.z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(y8 y8Var) throws GeneralSecurityException {
        if (y8Var.z() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        p8 p8Var = p8.UNKNOWN_HASH;
        int iOrdinal = y8Var.y().ordinal();
        if (iOrdinal == 1) {
            if (y8Var.z() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (iOrdinal == 3) {
            if (y8Var.z() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (y8Var.z() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final String b() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b9 c() {
        return b9.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ t d(bm bmVar) throws zzzw {
        return s8.B(bmVar, qm.a());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ void e(t tVar) throws GeneralSecurityException {
        k((s8) tVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b2<v8, s8> i() {
        return new i5(this, v8.class);
    }
}
