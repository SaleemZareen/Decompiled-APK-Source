package org.apache.http.cookie;

import java.util.Locale;

/* JADX INFO: compiled from: CookieOrigin.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12548c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f12549d;

    public f(String str, int i, String str2, boolean z) {
        org.apache.http.j0.a.d(str, "Host");
        org.apache.http.j0.a.g(i, "Port");
        org.apache.http.j0.a.i(str2, "Path");
        this.f12546a = str.toLowerCase(Locale.ROOT);
        this.f12547b = i;
        if (org.apache.http.j0.i.b(str2)) {
            this.f12548c = "/";
        } else {
            this.f12548c = str2;
        }
        this.f12549d = z;
    }

    public String a() {
        return this.f12546a;
    }

    public String b() {
        return this.f12548c;
    }

    public int c() {
        return this.f12547b;
    }

    public boolean d() {
        return this.f12549d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        if (this.f12549d) {
            sb.append("(secure)");
        }
        sb.append(this.f12546a);
        sb.append(':');
        sb.append(Integer.toString(this.f12547b));
        sb.append(this.f12548c);
        sb.append(']');
        return sb.toString();
    }
}
