package org.apache.http.conn;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ClientConnectionRequest.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface e {
    void a();

    m b(long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException;
}
