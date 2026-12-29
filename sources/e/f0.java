package e;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import me.zhanghai.android.materialprogressbar.BuildConfig;

/* JADX INFO: compiled from: RealCall.java */
/* JADX INFO: loaded from: classes2.dex */
final class f0 implements j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final d0 f11406f;
    private okhttp3.internal.connection.j g;
    final g0 h;
    final boolean i;
    private boolean j;

    /* JADX INFO: compiled from: RealCall.java */
    final class a extends e.m0.d {
        private final k g;
        private volatile AtomicInteger h;

        a(k kVar) {
            super("OkHttp %s", f0.this.g());
            this.h = new AtomicInteger(0);
            this.g = kVar;
        }

        @Override // e.m0.d
        protected void k() {
            Throwable th;
            boolean z;
            IOException e2;
            f0.this.g.p();
            try {
                try {
                    z = true;
                    try {
                        this.g.a(f0.this, f0.this.d());
                    } catch (IOException e3) {
                        e2 = e3;
                        if (z) {
                            e.m0.j.f.l().s(4, "Callback failure for " + f0.this.h(), e2);
                        } else {
                            this.g.b(f0.this, e2);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        f0.this.cancel();
                        if (!z) {
                            IOException iOException = new IOException("canceled due to " + th);
                            iOException.addSuppressed(th);
                            this.g.b(f0.this, iOException);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    f0.this.f11406f.l().f(this);
                    throw th3;
                }
            } catch (IOException e4) {
                e2 = e4;
                z = false;
            } catch (Throwable th4) {
                th = th4;
                z = false;
            }
            f0.this.f11406f.l().f(this);
        }

        AtomicInteger l() {
            return this.h;
        }

        void m(ExecutorService executorService) {
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e2) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e2);
                    f0.this.g.l(interruptedIOException);
                    this.g.b(f0.this, interruptedIOException);
                    f0.this.f11406f.l().f(this);
                }
            } catch (Throwable th) {
                f0.this.f11406f.l().f(this);
                throw th;
            }
        }

        f0 n() {
            return f0.this;
        }

        String o() {
            return f0.this.h.i().m();
        }

        void p(a aVar) {
            this.h = aVar.h;
        }
    }

    private f0(d0 d0Var, g0 g0Var, boolean z) {
        this.f11406f = d0Var;
        this.h = g0Var;
        this.i = z;
    }

    static f0 e(d0 d0Var, g0 g0Var, boolean z) {
        f0 f0Var = new f0(d0Var, g0Var, z);
        f0Var.g = new okhttp3.internal.connection.j(d0Var, f0Var);
        return f0Var;
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f0 clone() {
        return e(this.f11406f, this.h, this.i);
    }

    @Override // e.j
    public void cancel() {
        this.g.d();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x00a5  */
    i0 d() throws Throwable {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f11406f.t());
        arrayList.add(new e.m0.h.j(this.f11406f));
        arrayList.add(new e.m0.h.a(this.f11406f.k()));
        arrayList.add(new e.m0.g.a(this.f11406f.u()));
        arrayList.add(new okhttp3.internal.connection.b(this.f11406f));
        if (!this.i) {
            arrayList.addAll(this.f11406f.v());
        }
        arrayList.add(new e.m0.h.b(this.i));
        boolean z = false;
        try {
            i0 i0VarD = new e.m0.h.g(arrayList, this.g, null, 0, this.h, this, this.f11406f.g(), this.f11406f.F(), this.f11406f.K()).d(this.h);
            if (this.g.i()) {
                e.m0.e.f(i0VarD);
                throw new IOException("Canceled");
            }
            this.g.l(null);
            return i0VarD;
        } catch (IOException e2) {
            try {
                throw this.g.l(e2);
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    this.g.l(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z) {
                this.g.l(null);
            }
            throw th;
        }
    }

    String g() {
        return this.h.i().C();
    }

    String h() {
        StringBuilder sb = new StringBuilder();
        sb.append(x() ? "canceled " : BuildConfig.FLAVOR);
        sb.append(this.i ? "web socket" : "call");
        sb.append(" to ");
        sb.append(g());
        return sb.toString();
    }

    @Override // e.j
    public i0 j() throws IOException {
        synchronized (this) {
            if (this.j) {
                throw new IllegalStateException("Already Executed");
            }
            this.j = true;
        }
        this.g.p();
        this.g.b();
        try {
            this.f11406f.l().b(this);
            return d();
        } finally {
            this.f11406f.l().g(this);
        }
    }

    @Override // e.j
    public void j0(k kVar) {
        synchronized (this) {
            if (this.j) {
                throw new IllegalStateException("Already Executed");
            }
            this.j = true;
        }
        this.g.b();
        this.f11406f.l().a(new a(kVar));
    }

    @Override // e.j
    public g0 n() {
        return this.h;
    }

    @Override // e.j
    public boolean x() {
        return this.g.i();
    }
}
