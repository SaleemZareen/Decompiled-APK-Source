package e.m0;

/* JADX INFO: compiled from: NamedRunnable.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final String f11468f;

    public d(String str, Object... objArr) {
        this.f11468f = e.p(str, objArr);
    }

    protected abstract void k();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f11468f);
        try {
            k();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
