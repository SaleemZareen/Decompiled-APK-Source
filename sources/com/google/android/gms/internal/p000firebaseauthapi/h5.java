package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class h5 extends c2<j2, s8> {
    h5(Class cls) {
        super(cls);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.c2
    public final /* bridge */ /* synthetic */ j2 b(s8 s8Var) throws GeneralSecurityException {
        s8 s8Var2 = s8Var;
        p8 p8VarY = s8Var2.z().y();
        SecretKeySpec secretKeySpec = new SecretKeySpec(s8Var2.A().z(), "HMAC");
        int iZ = s8Var2.z().z();
        p8 p8Var = p8.UNKNOWN_HASH;
        int iOrdinal = p8VarY.ordinal();
        if (iOrdinal == 1) {
            return new zb(new yb("HMACSHA1", secretKeySpec), iZ);
        }
        if (iOrdinal == 3) {
            return new zb(new yb("HMACSHA256", secretKeySpec), iZ);
        }
        if (iOrdinal == 4) {
            return new zb(new yb("HMACSHA512", secretKeySpec), iZ);
        }
        throw new GeneralSecurityException("unknown hash");
    }
}
