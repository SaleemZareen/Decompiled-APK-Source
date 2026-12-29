package c.a.a.c;

/* JADX INFO: compiled from: RunnableDisposable.java */
/* JADX INFO: loaded from: classes2.dex */
final class f extends e<Runnable> {
    private static final long serialVersionUID = -8219729196779211169L;

    f(Runnable runnable) {
        super(runnable);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // c.a.a.c.e
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void b(Runnable runnable) {
        runnable.run();
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public String toString() {
        return "RunnableDisposable(disposed=" + a() + ", " + get() + ")";
    }
}
