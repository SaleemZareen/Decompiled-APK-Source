package org.apache.http.d0.h;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.f0.s;
import org.apache.http.n;

/* JADX INFO: compiled from: AbstractMessageWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b<T extends org.apache.http.n> implements org.apache.http.e0.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final org.apache.http.e0.g f12571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final org.apache.http.j0.d f12572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final s f12573c;

    @Deprecated
    public b(org.apache.http.e0.g gVar, s sVar, org.apache.http.g0.e eVar) {
        org.apache.http.j0.a.i(gVar, "Session input buffer");
        this.f12571a = gVar;
        this.f12572b = new org.apache.http.j0.d(128);
        this.f12573c = sVar == null ? org.apache.http.f0.i.f12603a : sVar;
    }

    @Override // org.apache.http.e0.d
    public void a(T t) throws HttpException, IOException {
        org.apache.http.j0.a.i(t, "HTTP message");
        b(t);
        org.apache.http.g gVarY = t.y();
        while (gVarY.hasNext()) {
            this.f12571a.c(this.f12573c.b(this.f12572b, gVarY.c()));
        }
        this.f12572b.h();
        this.f12571a.c(this.f12572b);
    }

    protected abstract void b(T t) throws IOException;
}
