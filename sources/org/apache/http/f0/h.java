package org.apache.http.f0;

import java.util.Locale;
import org.apache.http.w;
import org.apache.http.y;

/* JADX INFO: compiled from: BasicHttpResponse.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends a implements org.apache.http.q {
    private y h;
    private org.apache.http.v i;
    private int j;
    private String k;
    private org.apache.http.j l;
    private final w m;
    private Locale n;

    public h(y yVar, w wVar, Locale locale) {
        org.apache.http.j0.a.i(yVar, "Status line");
        this.h = yVar;
        this.i = yVar.a();
        this.j = yVar.c();
        this.k = yVar.d();
        this.m = wVar;
        this.n = locale;
    }

    @Override // org.apache.http.q
    public y C() {
        if (this.h == null) {
            org.apache.http.v vVar = this.i;
            if (vVar == null) {
                vVar = org.apache.http.t.k;
            }
            int i = this.j;
            String strG = this.k;
            if (strG == null) {
                strG = G(i);
            }
            this.h = new n(vVar, i, strG);
        }
        return this.h;
    }

    protected String G(int i) {
        w wVar = this.m;
        if (wVar == null) {
            return null;
        }
        Locale locale = this.n;
        if (locale == null) {
            locale = Locale.getDefault();
        }
        return wVar.a(i, locale);
    }

    @Override // org.apache.http.n
    public org.apache.http.v a() {
        return this.i;
    }

    @Override // org.apache.http.q
    public org.apache.http.j c() {
        return this.l;
    }

    @Override // org.apache.http.q
    public void d(org.apache.http.j jVar) {
        this.l = jVar;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C());
        sb.append(' ');
        sb.append(this.f12594f);
        if (this.l != null) {
            sb.append(' ');
            sb.append(this.l);
        }
        return sb.toString();
    }

    public h(y yVar) {
        org.apache.http.j0.a.i(yVar, "Status line");
        this.h = yVar;
        this.i = yVar.a();
        this.j = yVar.c();
        this.k = yVar.d();
        this.m = null;
        this.n = null;
    }
}
