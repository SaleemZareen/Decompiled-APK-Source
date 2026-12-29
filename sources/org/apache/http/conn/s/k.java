package org.apache.http.conn.s;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: compiled from: SchemeSocketFactoryAdaptor.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
class k implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f12532a;

    k(l lVar) {
        this.f12532a = lVar;
    }

    @Override // org.apache.http.conn.s.j
    public boolean a(Socket socket) throws IllegalArgumentException {
        return this.f12532a.a(socket);
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return obj instanceof k ? this.f12532a.equals(((k) obj).f12532a) : this.f12532a.equals(obj);
    }

    @Override // org.apache.http.conn.s.j
    public Socket f(org.apache.http.g0.e eVar) throws IOException {
        return this.f12532a.c();
    }

    @Override // org.apache.http.conn.s.j
    public Socket g(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, org.apache.http.g0.e eVar) throws IOException {
        InetAddress address;
        int port;
        String hostName = inetSocketAddress.getHostName();
        int port2 = inetSocketAddress.getPort();
        if (inetSocketAddress2 != null) {
            address = inetSocketAddress2.getAddress();
            port = inetSocketAddress2.getPort();
        } else {
            address = null;
            port = 0;
        }
        return this.f12532a.b(socket, hostName, port2, address, port, eVar);
    }

    public int hashCode() {
        return this.f12532a.hashCode();
    }
}
