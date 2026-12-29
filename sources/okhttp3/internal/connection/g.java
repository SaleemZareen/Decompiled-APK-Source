package okhttp3.internal.connection;

import e.k0;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.Proxy;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RealConnectionPool.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g {
    private static final Executor g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), e.m0.e.H("OkHttp ConnectionPool", true));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f12296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f12297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f12298c = new Runnable() { // from class: okhttp3.internal.connection.a
        @Override // java.lang.Runnable
        public final void run() {
            this.f12274f.e();
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Deque<f> f12299d = new ArrayDeque();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final h f12300e = new h();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f12301f;

    public g(int i, long j, TimeUnit timeUnit) {
        this.f12296a = i;
        this.f12297b = timeUnit.toNanos(j);
        if (j > 0) {
            return;
        }
        throw new IllegalArgumentException("keepAliveDuration <= 0: " + j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public /* synthetic */ void e() {
        while (true) {
            long jA = a(System.nanoTime());
            if (jA == -1) {
                return;
            }
            if (jA > 0) {
                long j = jA / 1000000;
                long j2 = jA - (1000000 * j);
                synchronized (this) {
                    try {
                        wait(j, (int) j2);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    private int f(f fVar, long j) {
        List<Reference<j>> list = fVar.p;
        int i = 0;
        while (i < list.size()) {
            Reference<j> reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                e.m0.j.f.l().t("A connection to " + fVar.q().a().l() + " was leaked. Did you forget to close a response body?", ((j.b) reference).f12317a);
                list.remove(i);
                fVar.k = true;
                if (list.isEmpty()) {
                    fVar.q = j - this.f12297b;
                    return 0;
                }
            }
        }
        return list.size();
    }

    long a(long j) {
        synchronized (this) {
            f fVar = null;
            long j2 = Long.MIN_VALUE;
            int i = 0;
            int i2 = 0;
            for (f fVar2 : this.f12299d) {
                if (f(fVar2, j) > 0) {
                    i2++;
                } else {
                    i++;
                    long j3 = j - fVar2.q;
                    if (j3 > j2) {
                        fVar = fVar2;
                        j2 = j3;
                    }
                }
            }
            long j4 = this.f12297b;
            if (j2 < j4 && i <= this.f12296a) {
                if (i > 0) {
                    return j4 - j2;
                }
                if (i2 > 0) {
                    return j4;
                }
                this.f12301f = false;
                return -1L;
            }
            this.f12299d.remove(fVar);
            e.m0.e.g(fVar.s());
            return 0L;
        }
    }

    public void b(k0 k0Var, IOException iOException) {
        if (k0Var.b().type() != Proxy.Type.DIRECT) {
            e.e eVarA = k0Var.a();
            eVarA.i().connectFailed(eVarA.l().F(), k0Var.b().address(), iOException);
        }
        this.f12300e.b(k0Var);
    }

    boolean c(f fVar) {
        if (fVar.k || this.f12296a == 0) {
            this.f12299d.remove(fVar);
            return true;
        }
        notifyAll();
        return false;
    }

    void g(f fVar) {
        if (!this.f12301f) {
            this.f12301f = true;
            g.execute(this.f12298c);
        }
        this.f12299d.add(fVar);
    }

    boolean h(e.e eVar, j jVar, List<k0> list, boolean z) {
        for (f fVar : this.f12299d) {
            if (!z || fVar.n()) {
                if (fVar.l(eVar, list)) {
                    jVar.a(fVar);
                    return true;
                }
            }
        }
        return false;
    }
}
