package org.apache.http.conn.s;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: compiled from: PlainSocketFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class d implements l, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f12523a = null;

    public static d i() {
        return new d();
    }

    @Override // org.apache.http.conn.s.l, org.apache.http.conn.s.j
    public final boolean a(Socket socket) {
        return false;
    }

    @Override // org.apache.http.conn.s.l
    @Deprecated
    public Socket b(Socket socket, String str, int i, InetAddress inetAddress, int i2, org.apache.http.g0.e eVar) throws IOException {
        InetSocketAddress inetSocketAddress;
        if (inetAddress != null || i2 > 0) {
            if (i2 <= 0) {
                i2 = 0;
            }
            inetSocketAddress = new InetSocketAddress(inetAddress, i2);
        } else {
            inetSocketAddress = null;
        }
        a aVar = this.f12523a;
        return g(socket, new InetSocketAddress(aVar != null ? aVar.a(str) : InetAddress.getByName(str), i), inetSocketAddress, eVar);
    }

    @Override // org.apache.http.conn.s.l
    public Socket c() {
        return new Socket();
    }

    @Override // org.apache.http.conn.s.j
    public Socket f(org.apache.http.g0.e eVar) {
        return new Socket();
    }

    @Override // org.apache.http.conn.s.j
    public Socket g(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, org.apache.http.g0.e eVar) throws IOException {
        org.apache.http.j0.a.i(inetSocketAddress, "Remote address");
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        if (socket == null) {
            socket = c();
        }
        if (inetSocketAddress2 != null) {
            socket.setReuseAddress(org.apache.http.g0.c.c(eVar));
            socket.bind(inetSocketAddress2);
        }
        int iA = org.apache.http.g0.c.a(eVar);
        try {
            socket.setSoTimeout(org.apache.http.g0.c.d(eVar));
            socket.connect(inetSocketAddress, iA);
            return socket;
        } catch (SocketTimeoutException unused) {
            throw new ConnectTimeoutException("Connect to " + inetSocketAddress + " timed out");
        }
    }
}
