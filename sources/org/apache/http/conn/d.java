package org.apache.http.conn;

import java.io.IOException;
import java.net.InetAddress;

/* JADX INFO: compiled from: ClientConnectionOperator.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface d {
    void a(o oVar, org.apache.http.l lVar, org.apache.http.i0.e eVar, org.apache.http.g0.e eVar2) throws IOException;

    void b(o oVar, org.apache.http.l lVar, InetAddress inetAddress, org.apache.http.i0.e eVar, org.apache.http.g0.e eVar2) throws IOException;

    o c();
}
