package org.apache.http.d0.h;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: compiled from: SocketInputBuffer.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class n extends c implements org.apache.http.e0.b {
    private final Socket o;
    private boolean p;

    public n(Socket socket, int i, org.apache.http.g0.e eVar) throws IOException {
        org.apache.http.j0.a.i(socket, "Socket");
        this.o = socket;
        this.p = false;
        i = i < 0 ? socket.getReceiveBufferSize() : i;
        j(socket.getInputStream(), i < 1024 ? 1024 : i, eVar);
    }

    @Override // org.apache.http.e0.b
    public boolean c() {
        return this.p;
    }

    @Override // org.apache.http.e0.f
    public boolean d(int i) throws IOException {
        boolean zI = i();
        if (zI) {
            return zI;
        }
        int soTimeout = this.o.getSoTimeout();
        try {
            this.o.setSoTimeout(i);
            g();
            return i();
        } finally {
            this.o.setSoTimeout(soTimeout);
        }
    }

    @Override // org.apache.http.d0.h.c
    protected int g() throws IOException {
        int iG = super.g();
        this.p = iG == -1;
        return iG;
    }
}
