package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class i3 extends d2<h6> {
    i3() {
        super(h6.class, new g3(ub.class));
    }

    public static final void k(h6 h6Var) throws GeneralSecurityException {
        dc.b(h6Var.y(), 0);
        dc.a(h6Var.A().d());
        l(h6Var.z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(n6 n6Var) throws GeneralSecurityException {
        if (n6Var.y() < 12 || n6Var.y() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final String b() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b9 c() {
        return b9.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ t d(bm bmVar) throws zzzw {
        return h6.B(bmVar, qm.a());
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final /* bridge */ /* synthetic */ void e(t tVar) throws GeneralSecurityException {
        k((h6) tVar);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.d2
    public final b2<k6, h6> i() {
        return new h3(this, k6.class);
    }
}
