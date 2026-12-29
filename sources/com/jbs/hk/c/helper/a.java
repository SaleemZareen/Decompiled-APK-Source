package com.jbs.hk.c.helper;

import android.util.Base64;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: AesEncryption.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f11011a = {0, 1, 2, 3, 4, 5, 6, 7, 9, 10, 11, 12, 13, 14, 15, 0};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f11012b = false;

    private static String a(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            int i3 = i * 2;
            cArr2[i3] = cArr[i2 >>> 4];
            cArr2[i3 + 1] = cArr[i2 & 15];
        }
        return new String(cArr2);
    }

    public static String b(String str, String str2) throws GeneralSecurityException {
        try {
            return new String(c(f(str), f11011a, Base64.decode(str2, 2)), "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            throw new GeneralSecurityException(e2);
        }
    }

    public static byte[] c(SecretKeySpec secretKeySpec, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArr));
        return cipher.doFinal(bArr2);
    }

    public static String d(String str, String str2) throws GeneralSecurityException {
        try {
            SecretKeySpec secretKeySpecF = f(str);
            g("message", str2);
            String strEncodeToString = Base64.encodeToString(e(secretKeySpecF, f11011a, str2.getBytes("UTF-8")), 2);
            g("Base64.NO_WRAP", strEncodeToString);
            return strEncodeToString;
        } catch (UnsupportedEncodingException e2) {
            if (f11012b) {
                Log.e("AESCrypt", "UnsupportedEncodingException ", e2);
            }
            throw new GeneralSecurityException(e2);
        }
    }

    public static byte[] e(SecretKeySpec secretKeySpec, byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(1, secretKeySpec, new IvParameterSpec(bArr));
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        h("cipherText", bArrDoFinal);
        return bArrDoFinal;
    }

    private static SecretKeySpec f(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes("UTF-8");
        h("SHA-256 key ", bytes);
        return new SecretKeySpec(bytes, "AES");
    }

    private static void g(String str, String str2) {
        if (f11012b) {
            Log.d("AESCrypt", str + "[" + str2.length() + "] [" + str2 + "]");
        }
    }

    private static void h(String str, byte[] bArr) {
        if (f11012b) {
            Log.d("AESCrypt", str + "[" + bArr.length + "] [" + a(bArr) + "]");
        }
    }
}
