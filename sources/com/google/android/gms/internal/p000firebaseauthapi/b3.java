package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class b3 implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2<r1> f5757a;

    /* synthetic */ b3(o2 o2Var, a3 a3Var) {
        this.f5757a = o2Var;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r1
    public final byte[] a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        throw null;
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.r1
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length > 5) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 5);
            byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 5, length);
            Iterator<m2<r1>> it = this.f5757a.a(bArrCopyOfRange).iterator();
            while (it.hasNext()) {
                try {
                    return it.next().a().b(bArrCopyOfRange2, bArr2);
                } catch (GeneralSecurityException e2) {
                    Logger logger = c3.f5773a;
                    Level level = Level.INFO;
                    String strValueOf = String.valueOf(e2.toString());
                    logger.logp(level, "com.google.crypto.tink.aead.AeadWrapper$WrappedAead", "decrypt", strValueOf.length() != 0 ? "ciphertext prefix matches a key, but cannot decrypt: ".concat(strValueOf) : new String("ciphertext prefix matches a key, but cannot decrypt: "));
                }
            }
        }
        Iterator<m2<r1>> it2 = this.f5757a.a(u1.f6100a).iterator();
        while (it2.hasNext()) {
            try {
                return it2.next().a().b(bArr, bArr2);
            } catch (GeneralSecurityException unused) {
            }
        }
        throw new GeneralSecurityException("decryption failed");
    }
}
