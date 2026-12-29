package b.d.b.a.d.g0;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: compiled from: CharEscapers.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f2759a = new c("-_.*", true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f2760b = new c("-_.!~*'()@:$&,;=", false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f2761c = new c("-_.!~*'()@:$&,;=+/?", false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f2762d = new c("-_.!~*'():$&,;=", false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b f2763e = new c("-_.!~*'()@:$,;/?:", false);

    public static String a(String str) {
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static String b(String str) {
        return f2759a.a(str);
    }

    public static String c(String str) {
        return f2760b.a(str);
    }

    public static String d(String str) {
        return f2761c.a(str);
    }

    public static String e(String str) {
        return f2763e.a(str);
    }

    public static String f(String str) {
        return f2762d.a(str);
    }
}
