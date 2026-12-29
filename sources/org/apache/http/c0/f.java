package org.apache.http.c0;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import org.apache.http.ParseException;
import org.apache.http.j;
import org.apache.http.j0.i;
import org.apache.http.u;

/* JADX INFO: compiled from: ContentType.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements Serializable {
    public static final f A;
    public static final f i;
    public static final f j;
    public static final f k;
    public static final f l;
    public static final f m;
    public static final f n;
    public static final f o;
    public static final f p;
    public static final f q;
    public static final f r;
    public static final f s;
    private static final long serialVersionUID = -7768694718232371896L;
    public static final f t;
    public static final f u;
    public static final f v;
    public static final f w;
    public static final f x;
    public static final f y;
    public static final f z;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f12443f;
    private final Charset g;
    private final u[] h;

    static {
        Charset charset = org.apache.http.b.f12438c;
        f fVarB = b("application/atom+xml", charset);
        i = fVarB;
        f fVarB2 = b("application/x-www-form-urlencoded", charset);
        j = fVarB2;
        f fVarB3 = b("application/json", org.apache.http.b.f12436a);
        k = fVarB3;
        l = b("application/octet-stream", null);
        f fVarB4 = b("application/svg+xml", charset);
        m = fVarB4;
        f fVarB5 = b("application/xhtml+xml", charset);
        n = fVarB5;
        f fVarB6 = b("application/xml", charset);
        o = fVarB6;
        f fVarA = a("image/bmp");
        p = fVarA;
        f fVarA2 = a("image/gif");
        q = fVarA2;
        f fVarA3 = a("image/jpeg");
        r = fVarA3;
        f fVarA4 = a("image/png");
        s = fVarA4;
        f fVarA5 = a("image/svg+xml");
        t = fVarA5;
        f fVarA6 = a("image/tiff");
        u = fVarA6;
        f fVarA7 = a("image/webp");
        v = fVarA7;
        f fVarB7 = b("multipart/form-data", charset);
        w = fVarB7;
        f fVarB8 = b("text/html", charset);
        x = fVarB8;
        f fVarB9 = b("text/plain", charset);
        y = fVarB9;
        f fVarB10 = b("text/xml", charset);
        z = fVarB10;
        b("*/*", null);
        f[] fVarArr = {fVarB, fVarB2, fVarB3, fVarB4, fVarB5, fVarB6, fVarA, fVarA2, fVarA3, fVarA4, fVarA5, fVarA6, fVarA7, fVarB7, fVarB8, fVarB9, fVarB10};
        HashMap map = new HashMap();
        for (int i2 = 0; i2 < 17; i2++) {
            f fVar = fVarArr[i2];
            map.put(fVar.g(), fVar);
        }
        Collections.unmodifiableMap(map);
        A = y;
    }

    f(String str, Charset charset) {
        this.f12443f = str;
        this.g = charset;
        this.h = null;
    }

    public static f a(String str) {
        return b(str, null);
    }

    public static f b(String str, Charset charset) {
        org.apache.http.j0.a.d(str, "MIME type");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        org.apache.http.j0.a.a(h(lowerCase), "MIME type may not contain reserved characters");
        return new f(lowerCase, charset);
    }

    private static f c(String str, u[] uVarArr, boolean z2) {
        Charset charsetForName;
        int length = uVarArr.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                u uVar = uVarArr[i2];
                if (uVar.getName().equalsIgnoreCase("charset")) {
                    String value = uVar.getValue();
                    if (!i.b(value)) {
                        try {
                            charsetForName = Charset.forName(value);
                            break;
                        } catch (UnsupportedCharsetException e2) {
                            if (z2) {
                                throw e2;
                            }
                            charsetForName = null;
                            break;
                        }
                    }
                } else {
                    i2++;
                }
            }
            charsetForName = null;
            break;
        }
        if (uVarArr == null || uVarArr.length <= 0) {
            uVarArr = null;
        }
        return new f(str, charsetForName, uVarArr);
    }

    private static f d(org.apache.http.e eVar, boolean z2) {
        return c(eVar.getName(), eVar.e(), z2);
    }

    public static f e(j jVar) throws ParseException, UnsupportedCharsetException {
        org.apache.http.d dVarK;
        if (jVar != null && (dVarK = jVar.k()) != null) {
            org.apache.http.e[] eVarArrA = dVarK.a();
            if (eVarArrA.length > 0) {
                return d(eVarArrA[0], true);
            }
        }
        return null;
    }

    private static boolean h(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt == '\"' || cCharAt == ',' || cCharAt == ';') {
                return false;
            }
        }
        return true;
    }

    public Charset f() {
        return this.g;
    }

    public String g() {
        return this.f12443f;
    }

    public String toString() {
        org.apache.http.j0.d dVar = new org.apache.http.j0.d(64);
        dVar.b(this.f12443f);
        if (this.h != null) {
            dVar.b("; ");
            org.apache.http.f0.e.f12598a.g(dVar, this.h, false);
        } else if (this.g != null) {
            dVar.b("; charset=");
            dVar.b(this.g.name());
        }
        return dVar.toString();
    }

    f(String str, Charset charset, u[] uVarArr) {
        this.f12443f = str;
        this.g = charset;
        this.h = uVarArr;
    }
}
