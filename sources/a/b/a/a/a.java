package a.b.a.a;

/* JADX INFO: compiled from: ArchTaskExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a f129c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private c f130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f131b;

    private a() {
        b bVar = new b();
        this.f131b = bVar;
        this.f130a = bVar;
    }

    public static a c() {
        if (f129c != null) {
            return f129c;
        }
        synchronized (a.class) {
            if (f129c == null) {
                f129c = new a();
            }
        }
        return f129c;
    }

    @Override // a.b.a.a.c
    public boolean a() {
        return this.f130a.a();
    }

    @Override // a.b.a.a.c
    public void b(Runnable runnable) {
        this.f130a.b(runnable);
    }
}
