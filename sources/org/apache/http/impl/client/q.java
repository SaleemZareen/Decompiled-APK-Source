package org.apache.http.impl.client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.http.ProtocolException;

/* JADX INFO: compiled from: EntityEnclosingRequestWrapper.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class q extends u implements org.apache.http.k {
    private org.apache.http.j m;
    private boolean n;

    /* JADX INFO: compiled from: EntityEnclosingRequestWrapper.java */
    class a extends org.apache.http.c0.g {
        a(org.apache.http.j jVar) {
            super(jVar);
        }

        @Override // org.apache.http.c0.g, org.apache.http.j
        public void a(OutputStream outputStream) throws IOException {
            q.this.n = true;
            super.a(outputStream);
        }

        @Override // org.apache.http.c0.g, org.apache.http.j
        public InputStream m() throws IOException {
            q.this.n = true;
            return super.m();
        }
    }

    public q(org.apache.http.k kVar) throws ProtocolException {
        super(kVar);
        d(kVar.c());
    }

    @Override // org.apache.http.impl.client.u
    public boolean K() {
        org.apache.http.j jVar = this.m;
        return jVar == null || jVar.l() || !this.n;
    }

    @Override // org.apache.http.k
    public org.apache.http.j c() {
        return this.m;
    }

    @Override // org.apache.http.k
    public void d(org.apache.http.j jVar) {
        this.m = jVar != null ? new a(jVar) : null;
        this.n = false;
    }

    @Override // org.apache.http.k
    public boolean g() {
        org.apache.http.d dVarV = v("Expect");
        return dVarV != null && "100-continue".equalsIgnoreCase(dVarV.getValue());
    }
}
