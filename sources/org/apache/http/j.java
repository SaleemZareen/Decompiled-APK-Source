package org.apache.http;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: HttpEntity.java */
/* JADX INFO: loaded from: classes2.dex */
public interface j {
    void a(OutputStream outputStream) throws IOException;

    long c();

    d d();

    boolean g();

    boolean i();

    d k();

    boolean l();

    InputStream m() throws UnsupportedOperationException, IOException;
}
