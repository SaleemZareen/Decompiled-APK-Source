package f;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Timeout.java */
/* JADX INFO: loaded from: classes2.dex */
public class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f11613d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f11615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f11616c;

    /* JADX INFO: compiled from: Timeout.java */
    final class a extends u {
        a() {
        }

        @Override // f.u
        public u d(long j) {
            return this;
        }

        @Override // f.u
        public void f() throws IOException {
        }

        @Override // f.u
        public u g(long j, TimeUnit timeUnit) {
            return this;
        }
    }

    public u a() {
        this.f11614a = false;
        return this;
    }

    public u b() {
        this.f11616c = 0L;
        return this;
    }

    public long c() {
        if (this.f11614a) {
            return this.f11615b;
        }
        throw new IllegalStateException("No deadline");
    }

    public u d(long j) {
        this.f11614a = true;
        this.f11615b = j;
        return this;
    }

    public boolean e() {
        return this.f11614a;
    }

    public void f() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f11614a && this.f11615b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public u g(long j, TimeUnit timeUnit) {
        if (j >= 0) {
            if (timeUnit == null) {
                throw new IllegalArgumentException("unit == null");
            }
            this.f11616c = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException("timeout < 0: " + j);
    }

    public long h() {
        return this.f11616c;
    }
}
