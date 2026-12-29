package com.facebook.v.u;

import android.text.TextUtils;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    static String a(String str) {
        return TextUtils.join(" ", str.trim().split("\\s+"));
    }

    static int[] b(String str, int i) {
        int[] iArr = new int[i];
        byte[] bytes = a(str).getBytes(Charset.forName("UTF-8"));
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 < bytes.length) {
                iArr[i2] = bytes[i2] & 255;
            } else {
                iArr[i2] = 0;
            }
        }
        return iArr;
    }
}
