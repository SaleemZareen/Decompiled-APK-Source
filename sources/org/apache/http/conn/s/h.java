package org.apache.http.conn.s;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: compiled from: SchemeLayeredSocketFactoryAdaptor.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
class h extends k implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f12530b;

    h(c cVar) {
        super(cVar);
        this.f12530b = cVar;
    }

    @Override // org.apache.http.conn.s.f
    public Socket d(Socket socket, String str, int i, org.apache.http.g0.e eVar) throws IOException {
        return this.f12530b.e(socket, str, i, true);
    }
}
