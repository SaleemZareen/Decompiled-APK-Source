package org.apache.http.f0;

/* JADX INFO: compiled from: AbstractHttpMessage.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a implements org.apache.http.n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected q f12594f;

    @Deprecated
    protected org.apache.http.g0.e g;

    @Deprecated
    protected a(org.apache.http.g0.e eVar) {
        this.f12594f = new q();
        this.g = eVar;
    }

    @Override // org.apache.http.n
    public org.apache.http.d[] A(String str) {
        return this.f12594f.h(str);
    }

    @Override // org.apache.http.n
    public void B(org.apache.http.d[] dVarArr) {
        this.f12594f.l(dVarArr);
    }

    @Override // org.apache.http.n
    @Deprecated
    public org.apache.http.g0.e getParams() {
        if (this.g == null) {
            this.g = new org.apache.http.g0.b();
        }
        return this.g;
    }

    @Override // org.apache.http.n
    @Deprecated
    public void h(org.apache.http.g0.e eVar) {
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        this.g = eVar;
    }

    @Override // org.apache.http.n
    public void k(String str, String str2) {
        org.apache.http.j0.a.i(str, "Header name");
        this.f12594f.a(new b(str, str2));
    }

    @Override // org.apache.http.n
    public org.apache.http.g p(String str) {
        return this.f12594f.k(str);
    }

    @Override // org.apache.http.n
    public void q(org.apache.http.d dVar) {
        this.f12594f.a(dVar);
    }

    @Override // org.apache.http.n
    public void r(String str) {
        if (str == null) {
            return;
        }
        org.apache.http.g gVarI = this.f12594f.i();
        while (gVarI.hasNext()) {
            if (str.equalsIgnoreCase(gVarI.c().getName())) {
                gVarI.remove();
            }
        }
    }

    @Override // org.apache.http.n
    public boolean t(String str) {
        return this.f12594f.d(str);
    }

    @Override // org.apache.http.n
    public org.apache.http.d v(String str) {
        return this.f12594f.g(str);
    }

    @Override // org.apache.http.n
    public org.apache.http.d[] w() {
        return this.f12594f.e();
    }

    @Override // org.apache.http.n
    public org.apache.http.g y() {
        return this.f12594f.i();
    }

    @Override // org.apache.http.n
    public void z(String str, String str2) {
        org.apache.http.j0.a.i(str, "Header name");
        this.f12594f.m(new b(str, str2));
    }

    protected a() {
        this(null);
    }
}
