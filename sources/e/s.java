package e;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Dispatcher.java */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f11554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ExecutorService f11555d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11552a = 64;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11553b = 5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Deque<f0.a> f11556e = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Deque<f0.a> f11557f = new ArrayDeque();
    private final Deque<f0> g = new ArrayDeque();

    private f0.a d(String str) {
        for (f0.a aVar : this.f11557f) {
            if (aVar.o().equals(str)) {
                return aVar;
            }
        }
        for (f0.a aVar2 : this.f11556e) {
            if (aVar2.o().equals(str)) {
                return aVar2;
            }
        }
        return null;
    }

    private <T> void e(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.f11554c;
        }
        if (h() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private boolean h() {
        int i;
        boolean z;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<f0.a> it = this.f11556e.iterator();
            while (it.hasNext()) {
                f0.a next = it.next();
                if (this.f11557f.size() >= this.f11552a) {
                    break;
                }
                if (next.l().get() < this.f11553b) {
                    it.remove();
                    next.l().incrementAndGet();
                    arrayList.add(next);
                    this.f11557f.add(next);
                }
            }
            z = i() > 0;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            ((f0.a) arrayList.get(i)).m(c());
        }
        return z;
    }

    void a(f0.a aVar) {
        f0.a aVarD;
        synchronized (this) {
            this.f11556e.add(aVar);
            if (!aVar.n().i && (aVarD = d(aVar.o())) != null) {
                aVar.p(aVarD);
            }
        }
        h();
    }

    synchronized void b(f0 f0Var) {
        this.g.add(f0Var);
    }

    public synchronized ExecutorService c() {
        if (this.f11555d == null) {
            this.f11555d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), e.m0.e.H("OkHttp Dispatcher", false));
        }
        return this.f11555d;
    }

    void f(f0.a aVar) {
        aVar.l().decrementAndGet();
        e(this.f11557f, aVar);
    }

    void g(f0 f0Var) {
        e(this.g, f0Var);
    }

    public synchronized int i() {
        return this.f11557f.size() + this.g.size();
    }
}
