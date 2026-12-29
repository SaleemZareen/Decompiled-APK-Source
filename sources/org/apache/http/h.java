package org.apache.http;

import java.io.IOException;

/* JADX INFO: compiled from: HttpClientConnection.java */
/* JADX INFO: loaded from: classes2.dex */
public interface h extends i {
    void E0(k kVar) throws HttpException, IOException;

    void O(o oVar) throws HttpException, IOException;

    void X(q qVar) throws HttpException, IOException;

    boolean Y(int i) throws IOException;

    q Y0() throws HttpException, IOException;

    void flush() throws IOException;
}
