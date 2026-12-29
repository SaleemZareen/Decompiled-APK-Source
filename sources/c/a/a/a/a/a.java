package c.a.a.a.a;

import c.a.a.b.h;
import c.a.a.d.d;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: RxAndroidPlugins.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile d<Callable<h>, h> f2855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d<h, h> f2856b;

    static <T, R> R a(d<T, R> dVar, T t) {
        try {
            return dVar.apply(t);
        } catch (Throwable th) {
            io.reactivex.rxjava3.exceptions.a.a(th);
            throw null;
        }
    }

    static h b(d<Callable<h>, h> dVar, Callable<h> callable) {
        h hVar = (h) a(dVar, callable);
        Objects.requireNonNull(hVar, "Scheduler Callable returned null");
        return hVar;
    }

    static h c(Callable<h> callable) {
        try {
            h hVarCall = callable.call();
            if (hVarCall != null) {
                return hVarCall;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            io.reactivex.rxjava3.exceptions.a.a(th);
            throw null;
        }
    }

    public static h d(Callable<h> callable) {
        Objects.requireNonNull(callable, "scheduler == null");
        d<Callable<h>, h> dVar = f2855a;
        return dVar == null ? c(callable) : b(dVar, callable);
    }

    public static h e(h hVar) {
        Objects.requireNonNull(hVar, "scheduler == null");
        d<h, h> dVar = f2856b;
        return dVar == null ? hVar : (h) a(dVar, hVar);
    }
}
