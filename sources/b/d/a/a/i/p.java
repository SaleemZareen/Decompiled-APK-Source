package b.d.a.a.i;

/* JADX INFO: compiled from: TransportImpl.java */
/* JADX INFO: loaded from: classes.dex */
final class p<T> implements b.d.a.a.f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f2321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2322b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b.d.a.a.b f2323c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b.d.a.a.e<T, byte[]> f2324d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q f2325e;

    p(m mVar, String str, b.d.a.a.b bVar, b.d.a.a.e<T, byte[]> eVar, q qVar) {
        this.f2321a = mVar;
        this.f2322b = str;
        this.f2323c = bVar;
        this.f2324d = eVar;
        this.f2325e = qVar;
    }

    static /* synthetic */ void c(Exception exc) {
    }

    @Override // b.d.a.a.f
    public void a(b.d.a.a.c<T> cVar) {
        b(cVar, o.b());
    }

    @Override // b.d.a.a.f
    public void b(b.d.a.a.c<T> cVar, b.d.a.a.h hVar) {
        q qVar = this.f2325e;
        l.a aVarA = l.a();
        aVarA.e(this.f2321a);
        aVarA.c(cVar);
        aVarA.f(this.f2322b);
        aVarA.d(this.f2324d);
        aVarA.b(this.f2323c);
        qVar.a(aVarA.a(), hVar);
    }
}
