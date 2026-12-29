package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
public final class yb implements p5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThreadLocal<Mac> f6176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Key f6178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6179d;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:19:0x004a  */
    public yb(String str, Key key) throws GeneralSecurityException {
        byte b2;
        int i;
        xb xbVar = new xb(this);
        this.f6176a = xbVar;
        this.f6177b = str;
        this.f6178c = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (str) {
            case "HMACSHA1":
                b2 = 0;
                break;
            case "HMACSHA256":
                b2 = 1;
                break;
            case "HMACSHA384":
                b2 = 2;
                break;
            case "HMACSHA512":
                b2 = 3;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            i = 20;
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    i = 48;
                } else {
                    if (b2 != 3) {
                        throw new NoSuchAlgorithmException(str.length() != 0 ? "unknown Hmac algorithm: ".concat(str) : new String("unknown Hmac algorithm: "));
                    }
                    this.f6179d = 64;
                }
                xbVar.get();
            }
            i = 32;
        }
        this.f6179d = i;
        xbVar.get();
    }

    @Override // com.google.android.gms.internal.p000firebaseauthapi.p5
    public final byte[] a(byte[] bArr, int i) throws GeneralSecurityException {
        if (i > this.f6179d) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        this.f6176a.get().update(bArr);
        return Arrays.copyOf(this.f6176a.get().doFinal(), i);
    }
}
