package jxl.biff;

import java.io.UnsupportedEncodingException;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: StringHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static jxl.common.b f11851a = jxl.common.b.a(h0.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f11852b = "UnicodeLittle";

    private h0() {
    }

    public static void a(String str, byte[] bArr, int i) {
        byte[] bArrB = b(str);
        System.arraycopy(bArrB, 0, bArr, i, bArrB.length);
    }

    public static byte[] b(String str) {
        return str.getBytes();
    }

    public static byte[] c(String str, jxl.j jVar) {
        try {
            return str.getBytes(jVar.c());
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static String d(byte[] bArr, int i, int i2, jxl.j jVar) {
        if (i == 0) {
            return BuildConfig.FLAVOR;
        }
        try {
            return new String(bArr, i2, i, jVar.c());
        } catch (UnsupportedEncodingException e2) {
            f11851a.e(e2.toString());
            return BuildConfig.FLAVOR;
        }
    }

    public static void e(String str, byte[] bArr, int i) {
        byte[] bArrF = f(str);
        System.arraycopy(bArrF, 0, bArr, i, bArrF.length);
    }

    public static byte[] f(String str) {
        try {
            byte[] bytes = str.getBytes(f11852b);
            if (bytes.length != (str.length() * 2) + 2) {
                return bytes;
            }
            int length = bytes.length - 2;
            byte[] bArr = new byte[length];
            System.arraycopy(bytes, 2, bArr, 0, length);
            return bArr;
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static String g(byte[] bArr, int i, int i2) {
        int i3 = i * 2;
        try {
            byte[] bArr2 = new byte[i3];
            System.arraycopy(bArr, i2, bArr2, 0, i3);
            return new String(bArr2, f11852b);
        } catch (UnsupportedEncodingException unused) {
            return BuildConfig.FLAVOR;
        }
    }

    public static final String h(String str, String str2, String str3) {
        int iIndexOf = str.indexOf(str2);
        while (iIndexOf != -1) {
            StringBuffer stringBuffer = new StringBuffer(str.substring(0, iIndexOf));
            stringBuffer.append(str3);
            stringBuffer.append(str.substring(str2.length() + iIndexOf));
            str = stringBuffer.toString();
            iIndexOf = str.indexOf(str2, iIndexOf + str3.length());
        }
        return str;
    }
}
