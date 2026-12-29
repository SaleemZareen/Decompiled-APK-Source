package org.apache.http.i0;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.ProtocolException;
import org.apache.http.o;
import org.apache.http.q;
import org.apache.http.t;
import org.apache.http.v;

/* JADX INFO: compiled from: HttpRequestExecutor.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12630a;

    public h(int i) {
        org.apache.http.j0.a.j(i, "Wait for continue time");
        this.f12630a = i;
    }

    private static void b(org.apache.http.h hVar) {
        try {
            hVar.close();
        } catch (IOException unused) {
        }
    }

    protected boolean a(o oVar, q qVar) {
        int iC;
        return ("HEAD".equalsIgnoreCase(oVar.l().e()) || (iC = qVar.C().c()) < 200 || iC == 204 || iC == 304 || iC == 205) ? false : true;
    }

    protected q c(o oVar, org.apache.http.h hVar, e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        org.apache.http.j0.a.i(hVar, "Client connection");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        q qVarY0 = null;
        int iC = 0;
        while (true) {
            if (qVarY0 != null && iC >= 200) {
                return qVarY0;
            }
            qVarY0 = hVar.Y0();
            if (a(oVar, qVarY0)) {
                hVar.X(qVarY0);
            }
            iC = qVarY0.C().c();
        }
    }

    protected q d(o oVar, org.apache.http.h hVar, e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        org.apache.http.j0.a.i(hVar, "Client connection");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        eVar.b("http.connection", hVar);
        eVar.b("http.request_sent", Boolean.FALSE);
        hVar.O(oVar);
        q qVar = null;
        if (oVar instanceof org.apache.http.k) {
            boolean z = true;
            v vVarA = oVar.l().a();
            org.apache.http.k kVar = (org.apache.http.k) oVar;
            if (kVar.g() && !vVarA.i(t.j)) {
                hVar.flush();
                if (hVar.Y(this.f12630a)) {
                    q qVarY0 = hVar.Y0();
                    if (a(oVar, qVarY0)) {
                        hVar.X(qVarY0);
                    }
                    int iC = qVarY0.C().c();
                    if (iC >= 200) {
                        z = false;
                        qVar = qVarY0;
                    } else if (iC != 100) {
                        throw new ProtocolException("Unexpected response: " + qVarY0.C());
                    }
                }
            }
            if (z) {
                hVar.E0(kVar);
            }
        }
        hVar.flush();
        eVar.b("http.request_sent", Boolean.TRUE);
        return qVar;
    }

    public q e(o oVar, org.apache.http.h hVar, e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        org.apache.http.j0.a.i(hVar, "Client connection");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        try {
            q qVarD = d(oVar, hVar, eVar);
            return qVarD == null ? c(oVar, hVar, eVar) : qVarD;
        } catch (IOException e2) {
            b(hVar);
            throw e2;
        } catch (RuntimeException e3) {
            b(hVar);
            throw e3;
        } catch (HttpException e4) {
            b(hVar);
            throw e4;
        }
    }

    public void f(q qVar, g gVar, e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(qVar, "HTTP response");
        org.apache.http.j0.a.i(gVar, "HTTP processor");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        eVar.b("http.response", qVar);
        gVar.c(qVar, eVar);
    }

    public void g(o oVar, g gVar, e eVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(oVar, "HTTP request");
        org.apache.http.j0.a.i(gVar, "HTTP processor");
        org.apache.http.j0.a.i(eVar, "HTTP context");
        eVar.b("http.request", oVar);
        gVar.a(oVar, eVar);
    }

    public h() {
        this(3000);
    }
}
