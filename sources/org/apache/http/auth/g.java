package org.apache.http.auth;

import java.util.Locale;

/* JADX INFO: compiled from: AuthScope.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f12421e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f12422f = null;
    public static final String g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f12426d;

    static {
        new g(null, -1, null, null);
    }

    public g(String str, int i, String str2, String str3) {
        this.f12425c = str == null ? f12421e : str.toLowerCase(Locale.ROOT);
        this.f12426d = i < 0 ? -1 : i;
        this.f12424b = str2 == null ? f12422f : str2;
        this.f12423a = str3 == null ? g : str3.toUpperCase(Locale.ROOT);
    }

    public int a(g gVar) {
        int i;
        if (org.apache.http.j0.h.a(this.f12423a, gVar.f12423a)) {
            i = 1;
        } else {
            String str = this.f12423a;
            String str2 = g;
            if (str != str2 && gVar.f12423a != str2) {
                return -1;
            }
            i = 0;
        }
        if (org.apache.http.j0.h.a(this.f12424b, gVar.f12424b)) {
            i += 2;
        } else {
            String str3 = this.f12424b;
            String str4 = f12422f;
            if (str3 != str4 && gVar.f12424b != str4) {
                return -1;
            }
        }
        int i2 = this.f12426d;
        int i3 = gVar.f12426d;
        if (i2 == i3) {
            i += 4;
        } else if (i2 != -1 && i3 != -1) {
            return -1;
        }
        if (org.apache.http.j0.h.a(this.f12425c, gVar.f12425c)) {
            return i + 8;
        }
        String str5 = this.f12425c;
        String str6 = f12421e;
        if (str5 == str6 || gVar.f12425c == str6) {
            return i;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return super.equals(obj);
        }
        g gVar = (g) obj;
        return org.apache.http.j0.h.a(this.f12425c, gVar.f12425c) && this.f12426d == gVar.f12426d && org.apache.http.j0.h.a(this.f12424b, gVar.f12424b) && org.apache.http.j0.h.a(this.f12423a, gVar.f12423a);
    }

    public int hashCode() {
        return org.apache.http.j0.h.d(org.apache.http.j0.h.d(org.apache.http.j0.h.c(org.apache.http.j0.h.d(17, this.f12425c), this.f12426d), this.f12424b), this.f12423a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f12423a;
        if (str != null) {
            sb.append(str.toUpperCase(Locale.ROOT));
            sb.append(' ');
        }
        if (this.f12424b != null) {
            sb.append('\'');
            sb.append(this.f12424b);
            sb.append('\'');
        } else {
            sb.append("<any realm>");
        }
        if (this.f12425c != null) {
            sb.append('@');
            sb.append(this.f12425c);
            if (this.f12426d >= 0) {
                sb.append(':');
                sb.append(this.f12426d);
            }
        }
        return sb.toString();
    }

    public g(org.apache.http.l lVar, String str, String str2) {
        org.apache.http.j0.a.i(lVar, "Host");
        String strC = lVar.c();
        Locale locale = Locale.ROOT;
        this.f12425c = strC.toLowerCase(locale);
        this.f12426d = lVar.d() < 0 ? -1 : lVar.d();
        this.f12424b = str == null ? f12422f : str;
        this.f12423a = str2 == null ? g : str2.toUpperCase(locale);
    }
}
