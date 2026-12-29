package org.apache.http.j0;

import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: EncodingUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f {
    public static byte[] a(String str) {
        a.i(str, "Input");
        return str.getBytes(org.apache.http.b.f12437b);
    }

    public static byte[] b(String str, String str2) {
        a.i(str, "Input");
        a.e(str2, "Charset");
        try {
            return str.getBytes(str2);
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes();
        }
    }
}
