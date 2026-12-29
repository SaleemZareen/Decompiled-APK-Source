package c.a.a.b;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: Observable.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e<T> implements f<T> {

    /* JADX INFO: compiled from: Observable.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2866a;

        static {
            int[] iArr = new int[c.a.a.b.a.values().length];
            f2866a = iArr;
            try {
                iArr[c.a.a.b.a.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2866a[c.a.a.b.a.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2866a[c.a.a.b.a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2866a[c.a.a.b.a.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static int b() {
        return c.b();
    }

    public static <T> e<T> c(Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return c.a.a.f.a.m(new c.a.a.e.e.b.b(callable));
    }

    @Override // c.a.a.b.f
    public final void a(g<? super T> gVar) {
        Objects.requireNonNull(gVar, "observer is null");
        try {
            g<? super T> gVarS = c.a.a.f.a.s(this, gVar);
            Objects.requireNonNull(gVarS, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            i(gVarS);
        } catch (NullPointerException e2) {
            throw e2;
        } catch (Throwable th) {
            io.reactivex.rxjava3.exceptions.a.b(th);
            c.a.a.f.a.o(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final b d() {
        return c.a.a.f.a.j(new c.a.a.e.e.b.c(this));
    }

    public final e<T> e(h hVar) {
        return f(hVar, false, b());
    }

    public final e<T> f(h hVar, boolean z, int i) {
        Objects.requireNonNull(hVar, "scheduler is null");
        c.a.a.e.b.b.a(i, "bufferSize");
        return c.a.a.f.a.m(new c.a.a.e.e.b.d(this, hVar, z, i));
    }

    public final d<T> g() {
        return c.a.a.f.a.l(new c.a.a.e.e.b.e(this));
    }

    public final i<T> h() {
        return c.a.a.f.a.n(new c.a.a.e.e.b.f(this, null));
    }

    protected abstract void i(g<? super T> gVar);

    public final e<T> j(h hVar) {
        Objects.requireNonNull(hVar, "scheduler is null");
        return c.a.a.f.a.m(new c.a.a.e.e.b.g(this, hVar));
    }

    public final c<T> k(c.a.a.b.a aVar) {
        Objects.requireNonNull(aVar, "strategy is null");
        c.a.a.e.e.a.b bVar = new c.a.a.e.e.a.b(this);
        int i = a.f2866a[aVar.ordinal()];
        if (i == 1) {
            return bVar.e();
        }
        if (i == 2) {
            return bVar.f();
        }
        if (i != 3) {
            return i != 4 ? bVar.c() : c.a.a.f.a.k(new c.a.a.e.e.a.e(bVar));
        }
        return bVar;
    }
}
