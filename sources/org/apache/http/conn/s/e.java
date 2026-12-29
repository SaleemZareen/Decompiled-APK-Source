package org.apache.http.conn.s;

import java.util.Locale;

/* JADX INFO: compiled from: Scheme.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f12525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f12526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f12527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f12528e;

    public e(String str, int i, j jVar) {
        org.apache.http.j0.a.i(str, "Scheme name");
        org.apache.http.j0.a.a(i > 0 && i <= 65535, "Port is invalid");
        org.apache.http.j0.a.i(jVar, "Socket factory");
        this.f12524a = str.toLowerCase(Locale.ENGLISH);
        this.f12526c = i;
        if (jVar instanceof f) {
            this.f12527d = true;
            this.f12525b = jVar;
        } else if (jVar instanceof b) {
            this.f12527d = true;
            this.f12525b = new g((b) jVar);
        } else {
            this.f12527d = false;
            this.f12525b = jVar;
        }
    }

    public final int a() {
        return this.f12526c;
    }

    public final String b() {
        return this.f12524a;
    }

    public final j c() {
        return this.f12525b;
    }

    public final boolean d() {
        return this.f12527d;
    }

    public final int e(int i) {
        return i <= 0 ? this.f12526c : i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f12524a.equals(eVar.f12524a) && this.f12526c == eVar.f12526c && this.f12527d == eVar.f12527d;
    }

    public int hashCode() {
        return org.apache.http.j0.h.e(org.apache.http.j0.h.d(org.apache.http.j0.h.c(17, this.f12526c), this.f12524a), this.f12527d);
    }

    public final String toString() {
        if (this.f12528e == null) {
            this.f12528e = this.f12524a + ':' + Integer.toString(this.f12526c);
        }
        return this.f12528e;
    }

    @Deprecated
    public e(String str, l lVar, int i) {
        org.apache.http.j0.a.i(str, "Scheme name");
        org.apache.http.j0.a.i(lVar, "Socket factory");
        org.apache.http.j0.a.a(i > 0 && i <= 65535, "Port is invalid");
        this.f12524a = str.toLowerCase(Locale.ENGLISH);
        if (lVar instanceof c) {
            this.f12525b = new h((c) lVar);
            this.f12527d = true;
        } else {
            this.f12525b = new k(lVar);
            this.f12527d = false;
        }
        this.f12526c = i;
    }
}
