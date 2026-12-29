package org.apache.http.d0.g;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.c0.e;
import org.apache.http.d0.h.g;
import org.apache.http.d0.h.l;
import org.apache.http.e0.f;
import org.apache.http.j;
import org.apache.http.n;

/* JADX INFO: compiled from: EntityDeserializer.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f12561a;

    public a(e eVar) {
        org.apache.http.j0.a.i(eVar, "Content length strategy");
        this.f12561a = eVar;
    }

    public j a(f fVar, n nVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(fVar, "Session input buffer");
        org.apache.http.j0.a.i(nVar, "HTTP message");
        return b(fVar, nVar);
    }

    protected org.apache.http.c0.b b(f fVar, n nVar) throws HttpException, IOException {
        org.apache.http.c0.b bVar = new org.apache.http.c0.b();
        long jA = this.f12561a.a(nVar);
        if (jA == -2) {
            bVar.e(true);
            bVar.t(-1L);
            bVar.s(new org.apache.http.d0.h.e(fVar));
        } else if (jA == -1) {
            bVar.e(false);
            bVar.t(-1L);
            bVar.s(new l(fVar));
        } else {
            bVar.e(false);
            bVar.t(jA);
            bVar.s(new g(fVar, jA));
        }
        org.apache.http.d dVarV = nVar.v("Content-Type");
        if (dVarV != null) {
            bVar.r(dVarV);
        }
        org.apache.http.d dVarV2 = nVar.v("Content-Encoding");
        if (dVarV2 != null) {
            bVar.p(dVarV2);
        }
        return bVar;
    }
}
