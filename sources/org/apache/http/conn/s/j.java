package org.apache.http.conn.s;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;

/* JADX INFO: compiled from: SchemeSocketFactory.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface j {
    boolean a(Socket socket) throws IllegalArgumentException;

    Socket f(org.apache.http.g0.e eVar) throws IOException;

    Socket g(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, org.apache.http.g0.e eVar) throws IOException;
}
