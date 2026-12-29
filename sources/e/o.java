package e;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ConnectionPool.java */
/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final okhttp3.internal.connection.g f11534a;

    public o() {
        this(5, 5L, TimeUnit.MINUTES);
    }

    public o(int i, long j, TimeUnit timeUnit) {
        this.f11534a = new okhttp3.internal.connection.g(i, j, timeUnit);
    }
}
