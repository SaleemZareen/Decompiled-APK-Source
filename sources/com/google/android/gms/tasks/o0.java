package com.google.android.gms.tasks;

import android.app.Activity;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes.dex */
final class o0<TResult> extends j<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f7226a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j0<TResult> f7227b = new j0<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f7229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TResult f7230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f7231f;

    o0() {
    }

    private final void A() {
        com.google.android.gms.common.internal.p.o(this.f7228c, "Task is not yet complete");
    }

    private final void B() {
        if (this.f7229d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void C() {
        if (this.f7228c) {
            throw DuplicateTaskCompletionException.a(this);
        }
    }

    private final void D() {
        synchronized (this.f7226a) {
            if (this.f7228c) {
                this.f7227b.b(this);
            }
        }
    }

    @Override // com.google.android.gms.tasks.j
    public final j<TResult> a(Executor executor, d dVar) {
        this.f7227b.a(new z(executor, dVar));
        D();
        return this;
    }

    @Override // com.google.android.gms.tasks.j
    public final j<TResult> b(e<TResult> eVar) {
        this.f7227b.a(new b0(l.f7221a, eVar));
        D();
        return this;
    }

    @Override // com.google.android.gms.tasks.j
    public final j<TResult> c(Executor executor, e<TResult> eVar) {
        this.f7227b.a(new b0(executor, eVar));
        D();
        return this;
    }

    @Override // com.google.android.gms.tasks.j
    public final j<TResult> d(Activity activity, f fVar) {
        d0 d0Var = new d0(l.f7221a, fVar);
        this.f7227b.a(d0Var);
        n0.l(activity).m(d0Var);
        D();
        return this;
    }

    @Override // com.google.android.gms.tasks.j
    public final j<TResult> e(f fVar) {
        f(l.f7221a, fVar);
        return this;
    }

    @Override // com.google.android.gms.tasks.j
    public final j<TResult> f(Executor executor, f fVar) {
        this.f7227b.a(new d0(executor, fVar));
        D();
        return this;
    }

    @Override // com.google.android.gms.tasks.j
    public final j<TResult> g(Activity activity, g<? super TResult> gVar) {
        f0 f0Var = new f0(l.f7221a, gVar);
        this.f7227b.a(f0Var);
        n0.l(activity).m(f0Var);
        D();
        return this;
    }

    @Override // com.google.android.gms.tasks.j
    public final j<TResult> h(g<? super TResult> gVar) {
        i(l.f7221a, gVar);
        return this;
    }

    @Override // com.google.android.gms.tasks.j
    public final j<TResult> i(Executor executor, g<? super TResult> gVar) {
        this.f7227b.a(new f0(executor, gVar));
        D();
        return this;
    }

    @Override // com.google.android.gms.tasks.j
    public final <TContinuationResult> j<TContinuationResult> j(c<TResult, TContinuationResult> cVar) {
        return k(l.f7221a, cVar);
    }

    @Override // com.google.android.gms.tasks.j
    public final <TContinuationResult> j<TContinuationResult> k(Executor executor, c<TResult, TContinuationResult> cVar) {
        o0 o0Var = new o0();
        this.f7227b.a(new v(executor, cVar, o0Var));
        D();
        return o0Var;
    }

    @Override // com.google.android.gms.tasks.j
    public final <TContinuationResult> j<TContinuationResult> l(c<TResult, j<TContinuationResult>> cVar) {
        return m(l.f7221a, cVar);
    }

    @Override // com.google.android.gms.tasks.j
    public final <TContinuationResult> j<TContinuationResult> m(Executor executor, c<TResult, j<TContinuationResult>> cVar) {
        o0 o0Var = new o0();
        this.f7227b.a(new x(executor, cVar, o0Var));
        D();
        return o0Var;
    }

    @Override // com.google.android.gms.tasks.j
    public final Exception n() {
        Exception exc;
        synchronized (this.f7226a) {
            exc = this.f7231f;
        }
        return exc;
    }

    @Override // com.google.android.gms.tasks.j
    public final TResult o() {
        TResult tresult;
        synchronized (this.f7226a) {
            A();
            B();
            Exception exc = this.f7231f;
            if (exc != null) {
                throw new RuntimeExecutionException(exc);
            }
            tresult = this.f7230e;
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.j
    public final <X extends Throwable> TResult p(Class<X> cls) throws Throwable {
        TResult tresult;
        synchronized (this.f7226a) {
            A();
            B();
            if (cls.isInstance(this.f7231f)) {
                throw cls.cast(this.f7231f);
            }
            Exception exc = this.f7231f;
            if (exc != null) {
                throw new RuntimeExecutionException(exc);
            }
            tresult = this.f7230e;
        }
        return tresult;
    }

    @Override // com.google.android.gms.tasks.j
    public final boolean q() {
        return this.f7229d;
    }

    @Override // com.google.android.gms.tasks.j
    public final boolean r() {
        boolean z;
        synchronized (this.f7226a) {
            z = this.f7228c;
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.j
    public final boolean s() {
        boolean z;
        synchronized (this.f7226a) {
            z = false;
            if (this.f7228c && !this.f7229d && this.f7231f == null) {
                z = true;
            }
        }
        return z;
    }

    @Override // com.google.android.gms.tasks.j
    public final <TContinuationResult> j<TContinuationResult> t(i<TResult, TContinuationResult> iVar) {
        Executor executor = l.f7221a;
        o0 o0Var = new o0();
        this.f7227b.a(new h0(executor, iVar, o0Var));
        D();
        return o0Var;
    }

    @Override // com.google.android.gms.tasks.j
    public final <TContinuationResult> j<TContinuationResult> u(Executor executor, i<TResult, TContinuationResult> iVar) {
        o0 o0Var = new o0();
        this.f7227b.a(new h0(executor, iVar, o0Var));
        D();
        return o0Var;
    }

    public final void v(Exception exc) {
        com.google.android.gms.common.internal.p.l(exc, "Exception must not be null");
        synchronized (this.f7226a) {
            C();
            this.f7228c = true;
            this.f7231f = exc;
        }
        this.f7227b.b(this);
    }

    public final void w(TResult tresult) {
        synchronized (this.f7226a) {
            C();
            this.f7228c = true;
            this.f7230e = tresult;
        }
        this.f7227b.b(this);
    }

    public final boolean x() {
        synchronized (this.f7226a) {
            if (this.f7228c) {
                return false;
            }
            this.f7228c = true;
            this.f7229d = true;
            this.f7227b.b(this);
            return true;
        }
    }

    public final boolean y(Exception exc) {
        com.google.android.gms.common.internal.p.l(exc, "Exception must not be null");
        synchronized (this.f7226a) {
            if (this.f7228c) {
                return false;
            }
            this.f7228c = true;
            this.f7231f = exc;
            this.f7227b.b(this);
            return true;
        }
    }

    public final boolean z(TResult tresult) {
        synchronized (this.f7226a) {
            if (this.f7228c) {
                return false;
            }
            this.f7228c = true;
            this.f7230e = tresult;
            this.f7227b.b(this);
            return true;
        }
    }
}
