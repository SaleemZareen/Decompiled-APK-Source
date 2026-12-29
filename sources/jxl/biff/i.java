package jxl.biff;

/* JADX INFO: compiled from: CellReferenceHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static jxl.common.b f11853a = jxl.common.b.a(i.class);

    private i() {
    }

    public static String a(int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        c(i, i2, stringBuffer);
        return stringBuffer.toString();
    }

    public static void b(int i, int i2, int i3, jxl.biff.formula.t tVar, StringBuffer stringBuffer) {
        stringBuffer.append(h0.h(tVar.c(i), "'", "''"));
        stringBuffer.append('!');
        c(i2, i3, stringBuffer);
    }

    public static void c(int i, int i2, StringBuffer stringBuffer) {
        g(i, stringBuffer);
        stringBuffer.append(Integer.toString(i2 + 1));
    }

    public static void d(int i, int i2, boolean z, int i3, boolean z2, jxl.biff.formula.t tVar, StringBuffer stringBuffer) {
        stringBuffer.append(tVar.c(i));
        stringBuffer.append('!');
        e(i2, z, i3, z2, stringBuffer);
    }

    public static void e(int i, boolean z, int i2, boolean z2, StringBuffer stringBuffer) {
        if (z) {
            stringBuffer.append('$');
        }
        g(i, stringBuffer);
        if (z2) {
            stringBuffer.append('$');
        }
        stringBuffer.append(Integer.toString(i2 + 1));
    }

    public static int f(String str) {
        int iH = h(str);
        String upperCase = str.toUpperCase();
        int iLastIndexOf = str.lastIndexOf(33) + 1;
        if (str.charAt(iLastIndexOf) == '$') {
            iLastIndexOf++;
        }
        if (str.charAt(iH - 1) == '$') {
            iH--;
        }
        int iCharAt = 0;
        for (int i = iLastIndexOf; i < iH; i++) {
            if (i != iLastIndexOf) {
                iCharAt = (iCharAt + 1) * 26;
            }
            iCharAt += upperCase.charAt(i) - 'A';
        }
        return iCharAt;
    }

    public static void g(int i, StringBuffer stringBuffer) {
        int i2 = i % 26;
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i3 = i / 26; i3 != 0; i3 /= 26) {
            stringBuffer2.append((char) (i2 + 65));
            i2 = (i3 % 26) - 1;
        }
        stringBuffer2.append((char) (i2 + 65));
        for (int length = stringBuffer2.length() - 1; length >= 0; length--) {
            stringBuffer.append(stringBuffer2.charAt(length));
        }
    }

    private static int h(String str) {
        int iLastIndexOf = str.lastIndexOf(33) + 1;
        boolean z = false;
        while (!z && iLastIndexOf < str.length()) {
            char cCharAt = str.charAt(iLastIndexOf);
            if (cCharAt < '0' || cCharAt > '9') {
                iLastIndexOf++;
            } else {
                z = true;
            }
        }
        return iLastIndexOf;
    }

    public static int i(String str) {
        try {
            return Integer.parseInt(str.substring(h(str))) - 1;
        } catch (NumberFormatException e2) {
            f11853a.f(e2, e2);
            return 65535;
        }
    }

    public static boolean j(String str) {
        return str.charAt(0) != '$';
    }

    public static boolean k(String str) {
        return str.charAt(h(str) - 1) != '$';
    }
}
