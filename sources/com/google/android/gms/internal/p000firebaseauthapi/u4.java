package com.google.android.gms.internal.p000firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@20.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class u4 {
    public static void a(a8 a8Var) throws GeneralSecurityException {
        jb.e(c(a8Var.y().y()));
        b(a8Var.y().z());
        if (a8Var.A() == r7.UNKNOWN_FORMAT) {
            throw new GeneralSecurityException("unknown EC point format");
        }
        w2.e(a8Var.z().y());
    }

    public static String b(p8 p8Var) throws NoSuchAlgorithmException {
        r7 r7Var = r7.UNKNOWN_FORMAT;
        k8 k8Var = k8.UNKNOWN_CURVE;
        p8 p8Var2 = p8.UNKNOWN_HASH;
        int iOrdinal = p8Var.ordinal();
        if (iOrdinal == 1) {
            return "HmacSha1";
        }
        if (iOrdinal == 3) {
            return "HmacSha256";
        }
        if (iOrdinal == 4) {
            return "HmacSha512";
        }
        String strValueOf = String.valueOf(p8Var);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 27);
        sb.append("hash unsupported for HMAC: ");
        sb.append(strValueOf);
        throw new NoSuchAlgorithmException(sb.toString());
    }

    public static int c(k8 k8Var) throws GeneralSecurityException {
        r7 r7Var = r7.UNKNOWN_FORMAT;
        k8 k8Var2 = k8.UNKNOWN_CURVE;
        p8 p8Var = p8.UNKNOWN_HASH;
        int iOrdinal = k8Var.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return 3;
                }
                String strValueOf = String.valueOf(k8Var);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 20);
                sb.append("unknown curve type: ");
                sb.append(strValueOf);
                throw new GeneralSecurityException(sb.toString());
            }
        }
        return i;
    }

    public static int d(r7 r7Var) throws GeneralSecurityException {
        r7 r7Var2 = r7.UNKNOWN_FORMAT;
        k8 k8Var = k8.UNKNOWN_CURVE;
        p8 p8Var = p8.UNKNOWN_HASH;
        int iOrdinal = r7Var.ordinal();
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return 3;
                }
                String strValueOf = String.valueOf(r7Var);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 22);
                sb.append("unknown point format: ");
                sb.append(strValueOf);
                throw new GeneralSecurityException(sb.toString());
            }
        }
        return i;
    }
}
