package org.apache.http.i0;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.ProtocolException;
import org.apache.http.o;
import org.apache.http.p;
import org.apache.http.t;
import org.apache.http.v;

/* JADX INFO: compiled from: RequestContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class j implements p {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f12632f;

    public j() {
        this(false);
    }

    @Override // org.apache.http.p
    public void a(o oVar, e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        if (oVar instanceof org.apache.http.k) {
            if (this.f12632f) {
                oVar.r("Transfer-Encoding");
                oVar.r("Content-Length");
            } else {
                if (oVar.t("Transfer-Encoding")) {
                    throw new ProtocolException("Transfer-encoding header already present");
                }
                if (oVar.t("Content-Length")) {
                    throw new ProtocolException("Content-Length header already present");
                }
            }
            v vVarA = oVar.l().a();
            org.apache.http.j jVarC = ((org.apache.http.k) oVar).c();
            if (jVarC == null) {
                oVar.k("Content-Length", "0");
                return;
            }
            if (!jVarC.g() && jVarC.c() >= 0) {
                oVar.k("Content-Length", Long.toString(jVarC.c()));
            } else {
                if (vVarA.i(t.j)) {
                    throw new ProtocolException("Chunked transfer encoding not allowed for " + vVarA);
                }
                oVar.k("Transfer-Encoding", "chunked");
            }
            if (jVarC.k() != null && !oVar.t("Content-Type")) {
                oVar.q(jVarC.k());
            }
            if (jVarC.d() == null || oVar.t("Content-Encoding")) {
                return;
            }
            oVar.q(jVarC.d());
        }
    }

    public j(boolean z) {
        this.f12632f = z;
    }
}
