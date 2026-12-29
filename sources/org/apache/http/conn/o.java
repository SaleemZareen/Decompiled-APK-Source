package org.apache.http.conn;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: compiled from: OperatedClientConnection.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface o extends org.apache.http.h, org.apache.http.m {
    void C1(boolean z, org.apache.http.g0.e eVar) throws IOException;

    void Z(Socket socket, org.apache.http.l lVar) throws IOException;

    boolean c();

    Socket q0();

    void w0(Socket socket, org.apache.http.l lVar, boolean z, org.apache.http.g0.e eVar) throws IOException;
}
