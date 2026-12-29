package org.apache.http.conn.s;

import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;

/* JADX INFO: compiled from: SocketFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface l {
    boolean a(Socket socket) throws IllegalArgumentException;

    Socket b(Socket socket, String str, int i, InetAddress inetAddress, int i2, org.apache.http.g0.e eVar) throws IOException;

    Socket c() throws IOException;
}
