package org.apache.http.impl.conn.s;

import java.util.concurrent.TimeUnit;
import org.apache.http.conn.ConnectionPoolTimeoutException;

/* JADX INFO: compiled from: PoolEntryRequest.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface e {
    void a();

    b b(long j, TimeUnit timeUnit) throws InterruptedException, ConnectionPoolTimeoutException;
}
