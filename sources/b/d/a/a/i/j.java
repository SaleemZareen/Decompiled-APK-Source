package b.d.a.a.i;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ExecutionModule_ExecutorFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements b.d.a.a.i.u.a.b<Executor> {

    /* JADX INFO: compiled from: ExecutionModule_ExecutorFactory.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final j f2314a = new j();
    }

    public static j a() {
        return a.f2314a;
    }

    public static Executor b() {
        Executor executorA = i.a();
        b.d.a.a.i.u.a.d.c(executorA, "Cannot return null from a non-@Nullable @Provides method");
        return executorA;
    }

    @Override // d.a.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return b();
    }
}
