package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class p4 implements v1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2<v1> f6032a;

    public p4(o2<v1> o2Var) {
        this.f6032a = o2Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.v1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length > 5) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, length);
            Iterator<m2<v1>> it = this.f6032a.a(bArrCopyOfRange).iterator();
            while (it.hasNext()) {
                try {
                    return it.next().a().a(bArrCopyOfRange2, null);
                } catch (GeneralSecurityException e2) {
                    Logger logger = q4.f6047a;
                    Level level = Level.INFO;
                    String strValueOf = String.valueOf(e2.toString());
                    logger.logp(level, "com.google.crypto.tink.hybrid.HybridDecryptWrapper$WrappedHybridDecrypt", "decrypt", strValueOf.length() != 0 ? "ciphertext prefix matches a key, but cannot decrypt: ".concat(strValueOf) : new String("ciphertext prefix matches a key, but cannot decrypt: "));
                }
            }
        }
        Iterator<m2<v1>> it2 = this.f6032a.a(u1.f6100a).iterator();
        while (it2.hasNext()) {
            try {
                return it2.next().a().a(bArr, null);
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}
