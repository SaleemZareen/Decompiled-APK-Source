package org.apache.http;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: compiled from: HttpConnection.java */
/* JADX INFO: loaded from: classes2.dex */
public interface i extends Closeable {
    void J(int i);

    boolean Q1();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    boolean isOpen();

    void shutdown() throws IOException;
}
