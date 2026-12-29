package org.apache.http.d0;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import org.apache.http.d0.h.n;
import org.apache.http.d0.h.o;
import org.apache.http.e0.g;
import org.apache.http.m;

/* JADX INFO: compiled from: SocketHttpClientConnection.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class f extends a implements m {
    private volatile boolean n;
    private volatile Socket o = null;

    private static void x(StringBuilder sb, SocketAddress socketAddress) {
        if (!(socketAddress instanceof InetSocketAddress)) {
            sb.append(socketAddress);
            return;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddress;
        sb.append(inetSocketAddress.getAddress() != null ? inetSocketAddress.getAddress().getHostAddress() : inetSocketAddress.getAddress());
        sb.append(':');
        sb.append(inetSocketAddress.getPort());
    }

    @Override // org.apache.http.i
    public void J(int i) {
        d();
        if (this.o != null) {
            try {
                this.o.setSoTimeout(i);
            } catch (SocketException unused) {
            }
        }
    }

    @Override // org.apache.http.i, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.n) {
            this.n = false;
            Socket socket = this.o;
            try {
                m();
                try {
                    try {
                        socket.shutdownOutput();
                    } catch (IOException unused) {
                    }
                    socket.shutdownInput();
                } catch (IOException | UnsupportedOperationException unused2) {
                }
            } finally {
                socket.close();
            }
        }
    }

    @Override // org.apache.http.d0.a
    protected void d() {
        org.apache.http.j0.b.a(this.n, "Connection is not open");
    }

    @Override // org.apache.http.i
    public boolean isOpen() {
        return this.n;
    }

    protected void p() {
        org.apache.http.j0.b.a(!this.n, "Connection is already open");
    }

    @Override // org.apache.http.m
    public InetAddress p1() {
        if (this.o != null) {
            return this.o.getInetAddress();
        }
        return null;
    }

    protected void s(Socket socket, org.apache.http.g0.e eVar) throws IOException {
        org.apache.http.j0.a.i(socket, "Socket");
        org.apache.http.j0.a.i(eVar, "HTTP parameters");
        this.o = socket;
        int iC = eVar.c("http.socket.buffer-size", -1);
        n(u(socket, iC, eVar), v(socket, iC, eVar), eVar);
        this.n = true;
    }

    @Override // org.apache.http.m
    public int s0() {
        if (this.o != null) {
            return this.o.getPort();
        }
        return -1;
    }

    @Override // org.apache.http.i
    public void shutdown() throws IOException {
        this.n = false;
        Socket socket = this.o;
        if (socket != null) {
            socket.close();
        }
    }

    public String toString() {
        if (this.o == null) {
            return super.toString();
        }
        StringBuilder sb = new StringBuilder();
        SocketAddress remoteSocketAddress = this.o.getRemoteSocketAddress();
        SocketAddress localSocketAddress = this.o.getLocalSocketAddress();
        if (remoteSocketAddress != null && localSocketAddress != null) {
            x(sb, localSocketAddress);
            sb.append("<->");
            x(sb, remoteSocketAddress);
        }
        return sb.toString();
    }

    protected org.apache.http.e0.f u(Socket socket, int i, org.apache.http.g0.e eVar) throws IOException {
        return new n(socket, i, eVar);
    }

    protected g v(Socket socket, int i, org.apache.http.g0.e eVar) throws IOException {
        return new o(socket, i, eVar);
    }
}
