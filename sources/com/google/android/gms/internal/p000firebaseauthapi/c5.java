package com.google.android.gms.internal.p000firebaseauthapi;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.io.CharConversionException;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class c5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f5774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5775b = "GenericIdpKeyset";

    public c5(Context context, String str, String str2) throws IOException {
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f5774a = PreferenceManager.getDefaultSharedPreferences(applicationContext);
        } else {
            this.f5774a = applicationContext.getSharedPreferences(str2, 0);
        }
    }

    private final byte[] c() throws IOException {
        try {
            String string = this.f5774a.getString(this.f5775b, null);
            if (string == null) {
                throw new FileNotFoundException(String.format("can't read keyset; the pref value %s does not exist", this.f5775b));
            }
            if (string.length() % 2 != 0) {
                throw new IllegalArgumentException("Expected a string of even length");
            }
            int length = string.length() / 2;
            byte[] bArr = new byte[length];
            for (int i = 0; i < length; i++) {
                int i2 = i + i;
                int iDigit = Character.digit(string.charAt(i2), 16);
                int iDigit2 = Character.digit(string.charAt(i2 + 1), 16);
                if (iDigit == -1 || iDigit2 == -1) {
                    throw new IllegalArgumentException("input is not hexadecimal");
                }
                bArr[i] = (byte) ((iDigit * 16) + iDigit2);
            }
            return bArr;
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", this.f5775b));
        }
    }

    public final p9 a() throws IOException {
        return p9.C(c(), qm.a());
    }

    public final n8 b() throws IOException {
        return n8.z(c(), qm.a());
    }
}
