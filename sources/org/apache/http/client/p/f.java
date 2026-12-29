package org.apache.http.client.p;

/* JADX INFO: compiled from: HttpEntityEnclosingRequestBase.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends l implements org.apache.http.k {
    private org.apache.http.j m;

    @Override // org.apache.http.k
    public org.apache.http.j c() {
        return this.m;
    }

    @Override // org.apache.http.client.p.b
    public Object clone() throws CloneNotSupportedException {
        f fVar = (f) super.clone();
        org.apache.http.j jVar = this.m;
        if (jVar != null) {
            fVar.m = (org.apache.http.j) org.apache.http.client.s.a.a(jVar);
        }
        return fVar;
    }

    @Override // org.apache.http.k
    public void d(org.apache.http.j jVar) {
        this.m = jVar;
    }

    @Override // org.apache.http.k
    public boolean g() {
        org.apache.http.d dVarV = v("Expect");
        return dVarV != null && "100-continue".equalsIgnoreCase(dVarV.getValue());
    }
}
