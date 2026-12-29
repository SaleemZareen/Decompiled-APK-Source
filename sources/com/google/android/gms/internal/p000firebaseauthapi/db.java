package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.InvalidKeyException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class db extends eb {
    public db(byte[] bArr) throws InvalidKeyException {
        super(bArr);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.eb
    final cb c(byte[] bArr, int i) throws InvalidKeyException {
        return new bb(bArr, i);
    }
}
