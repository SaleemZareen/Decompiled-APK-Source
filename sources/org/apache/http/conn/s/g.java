package org.apache.http.conn.s;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: compiled from: SchemeLayeredSocketFactoryAdaptor2.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
class g implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f12529a;

    g(b bVar) {
        this.f12529a = bVar;
    }

    @Override // org.apache.http.conn.s.j
    public boolean a(Socket socket) throws IllegalArgumentException {
        return this.f12529a.a(socket);
    }

    @Override // org.apache.http.conn.s.f
    public Socket d(Socket socket, String str, int i, org.apache.http.g0.e eVar) throws IOException {
        return this.f12529a.h(socket, str, i, true);
    }

    @Override // org.apache.http.conn.s.j
    public Socket f(org.apache.http.g0.e eVar) throws IOException {
        return this.f12529a.f(eVar);
    }

    @Override // org.apache.http.conn.s.j
    public Socket g(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, org.apache.http.g0.e eVar) throws IOException {
        return this.f12529a.g(socket, inetSocketAddress, inetSocketAddress2, eVar);
    }
}
