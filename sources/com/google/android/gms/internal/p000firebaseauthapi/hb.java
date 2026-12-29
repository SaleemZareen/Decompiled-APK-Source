package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPublicKey;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class hb implements w1 {
    public hb(ECPublicKey eCPublicKey, byte[] bArr, String str, int i, fb fbVar) throws GeneralSecurityException {
        jb.a(eCPublicKey.getW(), eCPublicKey.getParams().getCurve());
    }
}
