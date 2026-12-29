package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class m5 implements j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2<j2> f5976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f5977b = {0};

    /* synthetic */ m5(o2 o2Var, l5 l5Var) {
        this.f5976a = o2Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.j2
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length <= 5) {
            throw new GeneralSecurityException("tag too short");
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 5, length);
        for (m2<j2> m2Var : this.f5976a.a(bArrCopyOf)) {
            try {
                if (m2Var.c().equals(ha.LEGACY)) {
                    m2Var.a().a(bArrCopyOfRange, ab.b(bArr2, this.f5977b));
                    return;
                } else {
                    m2Var.a().a(bArrCopyOfRange, bArr2);
                    return;
                }
            } catch (GeneralSecurityException e2) {
                Logger logger = n5.f5998a;
                Level level = Level.INFO;
                String strValueOf = String.valueOf(e2);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 45);
                sb.append("tag prefix matches a key, but cannot verify: ");
                sb.append(strValueOf);
                logger.logp(level, "com.google.crypto.tink.mac.MacWrapper$WrappedMac", "verifyMac", sb.toString());
            }
        }
        Iterator<m2<j2>> it = this.f5976a.a(u1.f6100a).iterator();
        while (it.hasNext()) {
            try {
                it.next().a().a(bArr, bArr2);
                return;
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("invalid MAC");
    }
}
