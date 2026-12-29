package org.apache.http.conn;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ManagedClientConnection.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface m extends org.apache.http.h, l, n, g {
    void A(boolean z, org.apache.http.g0.e eVar) throws IOException;

    void J1();

    void T1(Object obj);

    void X0(long j, TimeUnit timeUnit);

    void b1();

    void m1(org.apache.http.conn.r.b bVar, org.apache.http.i0.e eVar, org.apache.http.g0.e eVar2) throws IOException;

    @Override // org.apache.http.conn.l
    org.apache.http.conn.r.b w();

    void z(org.apache.http.i0.e eVar, org.apache.http.g0.e eVar2) throws IOException;
}
