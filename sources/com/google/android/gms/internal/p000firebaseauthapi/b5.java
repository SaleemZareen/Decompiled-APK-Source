package com.google.android.gms.internal.p000firebaseauthapi;

import android.util.Log;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class b5 implements h2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f5758b = "b5";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KeyStore f5759a = new a5().f5741a;

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h2
    public final synchronized r1 a(String str) throws GeneralSecurityException {
        z4 z4Var;
        z4Var = new z4(dc.c("android-keystore://", str), this.f5759a);
        byte[] bArrA = bc.a(10);
        byte[] bArr = new byte[0];
        if (!Arrays.equals(bArrA, z4Var.b(z4Var.a(bArrA, bArr), bArr))) {
            throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
        }
        return z4Var;
    }

    final synchronized boolean b(String str) throws GeneralSecurityException {
        String strC;
        strC = dc.c("android-keystore://", str);
        try {
        } catch (NullPointerException unused) {
            Log.w(f5758b, "Keystore is temporarily unavailable, wait 20ms, reinitialize Keystore and try again.");
            try {
                Thread.sleep(20L);
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f5759a = keyStore;
                keyStore.load(null);
            } catch (IOException e2) {
                throw new GeneralSecurityException(e2);
            } catch (InterruptedException unused2) {
            }
            return this.f5759a.containsAlias(strC);
        }
        return this.f5759a.containsAlias(strC);
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.h2
    public final synchronized boolean zza(String str) {
        return str.toLowerCase(Locale.US).startsWith("android-keystore://");
    }
}
