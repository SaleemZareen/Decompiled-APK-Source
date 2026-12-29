package org.apache.http.impl.conn.s;

import java.util.concurrent.TimeUnit;
import org.apache.http.conn.o;

/* JADX INFO: compiled from: BasicPoolEntry.java */
/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class b extends org.apache.http.impl.conn.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f12748f;
    private long g;
    private final long h;
    private long i;

    public b(org.apache.http.conn.d dVar, org.apache.http.conn.r.b bVar, long j, TimeUnit timeUnit) {
        super(dVar, bVar);
        org.apache.http.j0.a.i(bVar, "HTTP route");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f12748f = jCurrentTimeMillis;
        if (j > 0) {
            this.h = jCurrentTimeMillis + timeUnit.toMillis(j);
        } else {
            this.h = Long.MAX_VALUE;
        }
        this.i = this.h;
    }

    @Override // org.apache.http.impl.conn.b
    protected void e() {
        super.e();
    }

    protected final o g() {
        return this.f12715b;
    }

    protected final org.apache.http.conn.r.b h() {
        return this.f12716c;
    }

    public boolean i(long j) {
        return j >= this.i;
    }

    public void j(long j, TimeUnit timeUnit) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.g = jCurrentTimeMillis;
        this.i = Math.min(this.h, j > 0 ? jCurrentTimeMillis + timeUnit.toMillis(j) : Long.MAX_VALUE);
    }
}
