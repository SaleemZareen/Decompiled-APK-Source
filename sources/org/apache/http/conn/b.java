package org.apache.http.conn;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ClientConnectionManager.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface b {
    org.apache.http.conn.s.i a();

    void b(m mVar, long j, TimeUnit timeUnit);

    e c(org.apache.http.conn.r.b bVar, Object obj);

    void shutdown();
}
