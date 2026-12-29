package org.apache.http.impl.conn;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.NoHttpResponseException;
import org.apache.http.ProtocolException;
import org.apache.http.f0.t;
import org.apache.http.f0.u;

/* JADX INFO: compiled from: DefaultHttpResponseParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class g extends org.apache.http.d0.h.a<org.apache.http.q> {
    private final org.apache.commons.logging.a g;
    private final org.apache.http.r h;
    private final org.apache.http.j0.d i;

    @Deprecated
    public g(org.apache.http.e0.f fVar, t tVar, org.apache.http.r rVar, org.apache.http.g0.e eVar) {
        super(fVar, tVar, eVar);
        this.g = org.apache.commons.logging.h.n(g.class);
        org.apache.http.j0.a.i(rVar, "Response factory");
        this.h = rVar;
        this.i = new org.apache.http.j0.d(128);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.apache.http.d0.h.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public org.apache.http.q b(org.apache.http.e0.f fVar) throws HttpException, IOException {
        int i = 0;
        while (true) {
            this.i.h();
            int iB = fVar.b(this.i);
            if (iB == -1 && i == 0) {
                throw new NoHttpResponseException("The target server failed to respond");
            }
            u uVar = new u(0, this.i.length());
            if (this.f12568d.b(this.i, uVar)) {
                return this.h.a(this.f12568d.a(this.i, uVar), null);
            }
            if (iB == -1 || f(this.i, i)) {
                throw new ProtocolException("The server failed to respond with a valid HTTP response");
            }
            if (this.g.d()) {
                this.g.a("Garbage in response: " + this.i.toString());
            }
            i++;
        }
    }

    protected boolean f(org.apache.http.j0.d dVar, int i) {
        return false;
    }
}
