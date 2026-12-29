package org.apache.http.d0.h;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: compiled from: SocketOutputBuffer.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class o extends d {
    public o(Socket socket, int i, org.apache.http.g0.e eVar) throws IOException {
        org.apache.http.j0.a.i(socket, "Socket");
        i = i < 0 ? socket.getSendBufferSize() : i;
        i(socket.getOutputStream(), i < 1024 ? 1024 : i, eVar);
    }
}
