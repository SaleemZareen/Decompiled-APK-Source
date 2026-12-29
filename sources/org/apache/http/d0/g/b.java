package org.apache.http.d0.g;

import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.HttpException;
import org.apache.http.c0.e;
import org.apache.http.d0.h.f;
import org.apache.http.d0.h.h;
import org.apache.http.d0.h.m;
import org.apache.http.e0.g;
import org.apache.http.j;
import org.apache.http.n;

/* JADX INFO: compiled from: EntitySerializer.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f12562a;

    public b(e eVar) {
        org.apache.http.j0.a.i(eVar, "Content length strategy");
        this.f12562a = eVar;
    }

    protected OutputStream a(g gVar, n nVar) throws HttpException, IOException {
        long jA = this.f12562a.a(nVar);
        if (jA == -2) {
            return new f(gVar);
        }
        return jA == -1 ? new m(gVar) : new h(gVar, jA);
    }

    public void b(g gVar, n nVar, j jVar) throws HttpException, IOException {
        org.apache.http.j0.a.i(gVar, "Session output buffer");
        org.apache.http.j0.a.i(nVar, "HTTP message");
        org.apache.http.j0.a.i(jVar, "HTTP entity");
        OutputStream outputStreamA = a(gVar, nVar);
        jVar.a(outputStreamA);
        outputStreamA.close();
    }
}
