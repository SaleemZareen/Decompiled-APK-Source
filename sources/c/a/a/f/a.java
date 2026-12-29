package c.a.a.f;

import c.a.a.b.b;
import c.a.a.b.g;
import c.a.a.b.h;
import c.a.a.b.i;
import c.a.a.d.c;
import c.a.a.d.d;
import c.a.a.d.e;
import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import io.reactivex.rxjava3.exceptions.UndeliverableException;
import java.util.Objects;

/* JADX INFO: compiled from: RxJavaPlugins.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile c<? super Throwable> f2928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static volatile d<? super Runnable, ? extends Runnable> f2929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static volatile d<? super e<h>, ? extends h> f2930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static volatile d<? super e<h>, ? extends h> f2931d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static volatile d<? super e<h>, ? extends h> f2932e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static volatile d<? super e<h>, ? extends h> f2933f;
    static volatile d<? super h, ? extends h> g;
    static volatile d<? super h, ? extends h> h;
    static volatile d<? super c.a.a.b.c, ? extends c.a.a.b.c> i;
    static volatile d<? super c.a.a.b.e, ? extends c.a.a.b.e> j;
    static volatile d<? super c.a.a.b.d, ? extends c.a.a.b.d> k;
    static volatile d<? super i, ? extends i> l;
    static volatile d<? super b, ? extends b> m;
    static volatile c.a.a.d.b<? super c.a.a.b.e, ? super g, ? extends g> n;

    static <T, U, R> R a(c.a.a.d.b<T, U, R> bVar, T t, U u) {
        try {
            return bVar.a(t, u);
        } catch (Throwable th) {
            throw c.a.a.e.h.a.d(th);
        }
    }

    static <T, R> R b(d<T, R> dVar, T t) {
        try {
            return dVar.apply(t);
        } catch (Throwable th) {
            throw c.a.a.e.h.a.d(th);
        }
    }

    static h c(d<? super e<h>, ? extends h> dVar, e<h> eVar) {
        Object objB = b(dVar, eVar);
        Objects.requireNonNull(objB, "Scheduler Supplier result can't be null");
        return (h) objB;
    }

    static h d(e<h> eVar) {
        try {
            h hVar = eVar.get();
            Objects.requireNonNull(hVar, "Scheduler Supplier result can't be null");
            return hVar;
        } catch (Throwable th) {
            throw c.a.a.e.h.a.d(th);
        }
    }

    public static h e(e<h> eVar) {
        Objects.requireNonNull(eVar, "Scheduler Supplier can't be null");
        d<? super e<h>, ? extends h> dVar = f2930c;
        return dVar == null ? d(eVar) : c(dVar, eVar);
    }

    public static h f(e<h> eVar) {
        Objects.requireNonNull(eVar, "Scheduler Supplier can't be null");
        d<? super e<h>, ? extends h> dVar = f2932e;
        return dVar == null ? d(eVar) : c(dVar, eVar);
    }

    public static h g(e<h> eVar) {
        Objects.requireNonNull(eVar, "Scheduler Supplier can't be null");
        d<? super e<h>, ? extends h> dVar = f2933f;
        return dVar == null ? d(eVar) : c(dVar, eVar);
    }

    public static h h(e<h> eVar) {
        Objects.requireNonNull(eVar, "Scheduler Supplier can't be null");
        d<? super e<h>, ? extends h> dVar = f2931d;
        return dVar == null ? d(eVar) : c(dVar, eVar);
    }

    static boolean i(Throwable th) {
        return (th instanceof OnErrorNotImplementedException) || (th instanceof MissingBackpressureException) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof CompositeException);
    }

    public static b j(b bVar) {
        d<? super b, ? extends b> dVar = m;
        return dVar != null ? (b) b(dVar, bVar) : bVar;
    }

    public static <T> c.a.a.b.c<T> k(c.a.a.b.c<T> cVar) {
        d<? super c.a.a.b.c, ? extends c.a.a.b.c> dVar = i;
        return dVar != null ? (c.a.a.b.c) b(dVar, cVar) : cVar;
    }

    public static <T> c.a.a.b.d<T> l(c.a.a.b.d<T> dVar) {
        d<? super c.a.a.b.d, ? extends c.a.a.b.d> dVar2 = k;
        return dVar2 != null ? (c.a.a.b.d) b(dVar2, dVar) : dVar;
    }

    public static <T> c.a.a.b.e<T> m(c.a.a.b.e<T> eVar) {
        d<? super c.a.a.b.e, ? extends c.a.a.b.e> dVar = j;
        return dVar != null ? (c.a.a.b.e) b(dVar, eVar) : eVar;
    }

    public static <T> i<T> n(i<T> iVar) {
        d<? super i, ? extends i> dVar = l;
        return dVar != null ? (i) b(dVar, iVar) : iVar;
    }

    public static void o(Throwable th) {
        c<? super Throwable> cVar = f2928a;
        if (th == null) {
            th = c.a.a.e.h.a.a("onError called with a null Throwable.");
        } else if (!i(th)) {
            th = new UndeliverableException(th);
        }
        if (cVar != null) {
            try {
                cVar.a(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                t(th2);
            }
        }
        th.printStackTrace();
        t(th);
    }

    public static h p(h hVar) {
        d<? super h, ? extends h> dVar = g;
        return dVar == null ? hVar : (h) b(dVar, hVar);
    }

    public static h q(h hVar) {
        d<? super h, ? extends h> dVar = h;
        return dVar == null ? hVar : (h) b(dVar, hVar);
    }

    public static Runnable r(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        d<? super Runnable, ? extends Runnable> dVar = f2929b;
        return dVar == null ? runnable : (Runnable) b(dVar, runnable);
    }

    public static <T> g<? super T> s(c.a.a.b.e<T> eVar, g<? super T> gVar) {
        c.a.a.d.b<? super c.a.a.b.e, ? super g, ? extends g> bVar = n;
        return bVar != null ? (g) a(bVar, eVar, gVar) : gVar;
    }

    static void t(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
