package b.d.b.a.d;

/* JADX INFO: compiled from: Sleeper.java */
/* JADX INFO: loaded from: classes.dex */
public interface z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f2802a = new a();

    /* JADX INFO: compiled from: Sleeper.java */
    static class a implements z {
        a() {
        }

        @Override // b.d.b.a.d.z
        public void a(long j) throws InterruptedException {
            Thread.sleep(j);
        }
    }

    void a(long j) throws InterruptedException;
}
