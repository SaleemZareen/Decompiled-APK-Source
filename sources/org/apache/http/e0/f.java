package org.apache.http.e0;

import java.io.IOException;

/* JADX INFO: compiled from: SessionInputBuffer.java */
/* JADX INFO: loaded from: classes2.dex */
public interface f {
    e a();

    int b(org.apache.http.j0.d dVar) throws IOException;

    @Deprecated
    boolean d(int i) throws IOException;

    int read() throws IOException;

    int read(byte[] bArr, int i, int i2) throws IOException;
}
