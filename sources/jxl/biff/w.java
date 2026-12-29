package jxl.biff;

/* JADX INFO: compiled from: EncodedURLHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static byte f11909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static byte f11910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static byte f11911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static byte f11912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static byte f11913e;

    static {
        jxl.common.b.a(w.class);
        f11909a = (byte) 1;
        f11910b = (byte) 2;
        f11911c = (byte) 3;
        f11912d = (byte) 4;
        f11913e = (byte) 5;
    }

    public static byte[] a(String str, jxl.j jVar) {
        return str.startsWith("http:") ? c(str, jVar) : b(str, jVar);
    }

    private static byte[] b(String str, jxl.j jVar) {
        int i;
        int iMax;
        String strSubstring;
        int length;
        g gVar = new g();
        if (str.charAt(1) == ':') {
            gVar.a(f11909a);
            gVar.a((byte) str.charAt(0));
            i = 2;
        } else {
            if (str.charAt(0) == '\\' || str.charAt(0) == '/') {
                gVar.a(f11910b);
            }
            i = 0;
        }
        while (true) {
            if (str.charAt(i) != '\\' && str.charAt(i) != '/') {
                break;
            }
            i++;
        }
        while (i < str.length()) {
            int iIndexOf = str.indexOf(47, i);
            int iIndexOf2 = str.indexOf(92, i);
            if (iIndexOf == -1 || iIndexOf2 == -1) {
                iMax = (iIndexOf == -1 || iIndexOf2 == -1) ? Math.max(iIndexOf, iIndexOf2) : 0;
            } else {
                iMax = Math.min(iIndexOf, iIndexOf2);
            }
            if (iMax == -1) {
                strSubstring = str.substring(i);
                length = str.length();
            } else {
                strSubstring = str.substring(i, iMax);
                length = iMax + 1;
            }
            if (!strSubstring.equals(".")) {
                if (strSubstring.equals("..")) {
                    gVar.a(f11912d);
                } else {
                    gVar.b(h0.c(strSubstring, jVar));
                }
            }
            if (length < str.length()) {
                gVar.a(f11911c);
            }
            i = length;
        }
        return gVar.d();
    }

    private static byte[] c(String str, jxl.j jVar) {
        g gVar = new g();
        gVar.a(f11913e);
        gVar.a((byte) str.length());
        gVar.b(h0.c(str, jVar));
        return gVar.d();
    }
}
