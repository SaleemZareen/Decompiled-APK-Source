package androidx.recyclerview.widget;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: AsyncDifferConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f1916a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f1917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h.d<T> f1918c;

    /* JADX INFO: compiled from: AsyncDifferConfig.java */
    public static final class a<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Object f1919d = new Object();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static Executor f1920e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Executor f1921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Executor f1922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final h.d<T> f1923c;

        public a(h.d<T> dVar) {
            this.f1923c = dVar;
        }

        public c<T> a() {
            if (this.f1922b == null) {
                synchronized (f1919d) {
                    if (f1920e == null) {
                        f1920e = Executors.newFixedThreadPool(2);
                    }
                }
                this.f1922b = f1920e;
            }
            return new c<>(this.f1921a, this.f1922b, this.f1923c);
        }
    }

    c(Executor executor, Executor executor2, h.d<T> dVar) {
        this.f1916a = executor;
        this.f1917b = executor2;
        this.f1918c = dVar;
    }

    public Executor a() {
        return this.f1917b;
    }

    public h.d<T> b() {
        return this.f1918c;
    }

    public Executor c() {
        return this.f1916a;
    }
}
