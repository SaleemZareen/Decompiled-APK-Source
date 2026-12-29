package org.apache.http.impl.conn;

import java.io.IOException;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: HttpPoolEntry.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
class j extends org.apache.http.h0.a<org.apache.http.conn.r.b, org.apache.http.conn.o> {
    private final org.apache.commons.logging.a i;
    private final org.apache.http.conn.r.f j;

    public j(org.apache.commons.logging.a aVar, String str, org.apache.http.conn.r.b bVar, org.apache.http.conn.o oVar, long j, TimeUnit timeUnit) {
        super(str, bVar, oVar, j, timeUnit);
        this.i = aVar;
        this.j = new org.apache.http.conn.r.f(bVar);
    }

    @Override // org.apache.http.h0.a
    public boolean d(long j) {
        boolean zD = super.d(j);
        if (zD && this.i.d()) {
            this.i.a("Connection " + this + " expired @ " + new Date(b()));
        }
        return zD;
    }

    public void g() {
        try {
            a().close();
        } catch (IOException e2) {
            this.i.b("I/O error closing connection", e2);
        }
    }

    org.apache.http.conn.r.b h() {
        return this.j.s();
    }

    org.apache.http.conn.r.b i() {
        return c();
    }

    org.apache.http.conn.r.f j() {
        return this.j;
    }

    public boolean k() {
        return !a().isOpen();
    }
}
