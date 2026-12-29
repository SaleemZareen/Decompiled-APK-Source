package b.d.a.a.i.x.j;

/* JADX INFO: compiled from: EventStoreConfig.java */
/* JADX INFO: loaded from: classes.dex */
abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final d f2382a;

    /* JADX INFO: compiled from: EventStoreConfig.java */
    static abstract class a {
        a() {
        }

        abstract d a();

        abstract a b(int i);

        abstract a c(long j);

        abstract a d(int i);

        abstract a e(int i);

        abstract a f(long j);
    }

    static {
        a aVarA = a();
        aVarA.f(10485760L);
        aVarA.d(200);
        aVarA.b(10000);
        aVarA.c(604800000L);
        aVarA.e(81920);
        f2382a = aVarA.a();
    }

    d() {
    }

    static a a() {
        return new b.d.a.a.i.x.j.a.b();
    }

    abstract int b();

    abstract long c();

    abstract int d();

    abstract int e();

    abstract long f();
}
