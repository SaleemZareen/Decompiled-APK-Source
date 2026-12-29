package org.apache.http.conn.ssl;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import javax.net.SocketFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import org.apache.http.conn.k;
import org.apache.http.l;

/* JADX INFO: compiled from: SSLSocketFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class f implements org.apache.http.conn.s.f, org.apache.http.conn.s.b, org.apache.http.conn.s.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final i f12535f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.net.ssl.SSLSocketFactory f12536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final org.apache.http.conn.s.a f12537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile i f12538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f12539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f12540e;

    static {
        new b();
        f12535f = new c();
        new g();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(SSLContext sSLContext, i iVar) {
        this(sSLContext.getSocketFactory(), null, null, iVar);
        org.apache.http.j0.a.i(sSLContext, "SSL context");
    }

    public static f l() throws SSLInitializationException {
        return new f(e.a(), f12535f);
    }

    private void m(SSLSocket sSLSocket) throws IOException {
        String[] strArr = this.f12539d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = this.f12540e;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
        n(sSLSocket);
    }

    private void o(SSLSocket sSLSocket, String str) throws IOException {
        try {
            this.f12538c.b(str, sSLSocket);
        } catch (IOException e2) {
            try {
                sSLSocket.close();
            } catch (Exception unused) {
            }
            throw e2;
        }
    }

    @Override // org.apache.http.conn.s.j
    public boolean a(Socket socket) throws IllegalArgumentException {
        org.apache.http.j0.a.i(socket, "Socket");
        org.apache.http.j0.b.a(socket instanceof SSLSocket, "Socket not created by this factory");
        org.apache.http.j0.b.a(!socket.isClosed(), "Socket is closed");
        return true;
    }

    @Override // org.apache.http.conn.s.l
    public Socket b(Socket socket, String str, int i, InetAddress inetAddress, int i2, org.apache.http.g0.e eVar) throws IOException {
        org.apache.http.conn.s.a aVar = this.f12537b;
        InetAddress inetAddressA = aVar != null ? aVar.a(str) : InetAddress.getByName(str);
        InetSocketAddress inetSocketAddress = null;
        if (inetAddress != null || i2 > 0) {
            if (i2 <= 0) {
                i2 = 0;
            }
            inetSocketAddress = new InetSocketAddress(inetAddress, i2);
        }
        return g(socket, new k(new l(str, i), inetAddressA, i), inetSocketAddress, eVar);
    }

    @Override // org.apache.http.conn.s.l
    public Socket c() throws IOException {
        return k(null);
    }

    @Override // org.apache.http.conn.s.f
    public Socket d(Socket socket, String str, int i, org.apache.http.g0.e eVar) throws IOException {
        return j(socket, str, i, null);
    }

    @Override // org.apache.http.conn.s.c
    public Socket e(Socket socket, String str, int i, boolean z) throws IOException {
        return h(socket, str, i, z);
    }

    @Override // org.apache.http.conn.s.j
    public Socket f(org.apache.http.g0.e eVar) throws IOException {
        return k(null);
    }

    @Override // org.apache.http.conn.s.j
    public Socket g(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, org.apache.http.g0.e eVar) throws IOException {
        org.apache.http.j0.a.i(inetSocketAddress, "Remote address");
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        l lVarA = inetSocketAddress instanceof k ? ((k) inetSocketAddress).a() : new l(inetSocketAddress.getHostName(), inetSocketAddress.getPort(), "https");
        int iD = org.apache.http.g0.c.d(eVar);
        int iA = org.apache.http.g0.c.a(eVar);
        socket.setSoTimeout(iD);
        return i(iA, socket, lVarA, inetSocketAddress, inetSocketAddress2, null);
    }

    @Override // org.apache.http.conn.s.b
    public Socket h(Socket socket, String str, int i, boolean z) throws IOException {
        return j(socket, str, i, null);
    }

    public Socket i(int i, Socket socket, l lVar, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, org.apache.http.i0.e eVar) throws IOException {
        org.apache.http.j0.a.i(lVar, "HTTP host");
        org.apache.http.j0.a.i(inetSocketAddress, "Remote address");
        if (socket == null) {
            socket = k(eVar);
        }
        if (inetSocketAddress2 != null) {
            socket.bind(inetSocketAddress2);
        }
        try {
            socket.connect(inetSocketAddress, i);
            if (!(socket instanceof SSLSocket)) {
                return j(socket, lVar.c(), inetSocketAddress.getPort(), eVar);
            }
            SSLSocket sSLSocket = (SSLSocket) socket;
            sSLSocket.startHandshake();
            o(sSLSocket, lVar.c());
            return socket;
        } catch (IOException e2) {
            try {
                socket.close();
            } catch (IOException unused) {
            }
            throw e2;
        }
    }

    public Socket j(Socket socket, String str, int i, org.apache.http.i0.e eVar) throws IOException {
        SSLSocket sSLSocket = (SSLSocket) this.f12536a.createSocket(socket, str, i, true);
        m(sSLSocket);
        sSLSocket.startHandshake();
        o(sSLSocket, str);
        return sSLSocket;
    }

    public Socket k(org.apache.http.i0.e eVar) throws IOException {
        return SocketFactory.getDefault().createSocket();
    }

    protected void n(SSLSocket sSLSocket) throws IOException {
    }

    public f(javax.net.ssl.SSLSocketFactory sSLSocketFactory, String[] strArr, String[] strArr2, i iVar) {
        org.apache.http.j0.a.i(sSLSocketFactory, "SSL socket factory");
        this.f12536a = sSLSocketFactory;
        this.f12539d = strArr;
        this.f12540e = strArr2;
        this.f12538c = iVar == null ? f12535f : iVar;
        this.f12537b = null;
    }
}
